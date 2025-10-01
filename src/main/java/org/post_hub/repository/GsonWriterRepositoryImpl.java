package org.post_hub.repository;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.post_hub.model.Label;
import org.post_hub.model.Status;
import org.post_hub.model.Writer;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class GsonWriterRepositoryImpl implements WriterRepository{
    private final Path WRITERS_FILE_PATH = Paths.get("src/main/resources/writers.json");
    private final Gson gson = new Gson();

    private List<Writer> getAllWritersInternal() {
        try {
            String json = Files.readString(WRITERS_FILE_PATH);
            Type targetClassType = new TypeToken<List<Writer>>() {}.getType();
            return gson.fromJson(json, targetClassType);
        } catch (IOException e) {
            return Collections.emptyList();
        }
    }

    private void writeWritersToFile(List<Writer> writers) {
        try {
            String json = gson.toJson(writers);
            Files.writeString(WRITERS_FILE_PATH, json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Long generateNewId(List<Writer> writers) {
        return writers.stream().mapToLong(Writer::getId).max().orElse(0L) + 1;
    }

    @Override
    public Writer getById(Long id) {
        return getAllWritersInternal().stream()
                .filter(writer -> writer.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Writer> getAll() {
        return getAllWritersInternal().stream()
                .filter(writer -> writer.getStatus() == Status.ACTIVE)
                .collect(Collectors.toList());
    }

    @Override
    public Writer save(Writer writerToSave) {
        List<Writer> currentWriters = getAllWritersInternal();

        if (currentWriters == null) {
            currentWriters = new java.util.ArrayList<>();
        }

        writerToSave.setId(generateNewId(currentWriters));
        currentWriters.add(writerToSave);
        writeWritersToFile(currentWriters);
        return writerToSave;
    }

    @Override
    public Writer update(Writer writerToUpdate) {
        List<Writer> currentWriters = getAllWritersInternal();
        List<Writer> updatedList = currentWriters.stream()
                .map(existingWriter -> {
                    if (existingWriter.getId().equals(writerToUpdate.getId())) {
                        return writerToUpdate;
                    }
                    return existingWriter;
                })
                .collect(Collectors.toList());
        writeWritersToFile(updatedList);
        return writerToUpdate;
    }

    @Override
    public void deleteById(Long id) {
        List<Writer> currentWriters = getAllWritersInternal();
        currentWriters.forEach(writer -> {
            if (writer.getId().equals(id)) {
                writer.setStatus(Status.DELETED);
            }
        });
        writeWritersToFile(currentWriters);
    }
}
