package org.post_hub.repository;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.post_hub.model.Label;
import org.post_hub.model.Status;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class GsonLabelRepositoryImpl implements LabelRepository{
    private final Path LABELS_FILE_PATH = Paths.get("src/main/resources/labels.json");
    private final Gson gson = new Gson();

    private List<Label> getAllLabelsInternal() {
        try {
            String json = Files.readString(LABELS_FILE_PATH);
            Type targetClassType = new TypeToken<List<Label>>() {}.getType();
            return gson.fromJson(json, targetClassType);
        } catch (IOException e) {
            return Collections.emptyList();
        }
    }

    private void writeLabelsToFile(List<Label> labels) {
        try {
            String json = gson.toJson(labels);
            Files.writeString(LABELS_FILE_PATH, json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Long generateNewId(List<Label> labels) {
        return labels.stream().mapToLong(Label::getId).max().orElse(0L) + 1;
    }

    @Override
    public Label getById(Long id) {
        return getAllLabelsInternal().stream()
                .filter(label -> label.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Label> getAll() {
        return getAllLabelsInternal().stream()
                .filter(label -> label.getStatus() == Status.ACTIVE)
                .collect(Collectors.toList());
    }

    @Override
    public Label save(Label labelToSave) {
        List<Label> currentLabels = getAllLabelsInternal();

        if (currentLabels == null) {
            currentLabels = new java.util.ArrayList<>();
        }

        labelToSave.setId(generateNewId(currentLabels));
        currentLabels.add(labelToSave);
        writeLabelsToFile(currentLabels);
        return labelToSave;
    }

    @Override
    public Label update(Label labelToUpdate) {
        List<Label> currentLabels = getAllLabelsInternal();
        List<Label> updatedList = currentLabels.stream()
                .map(existingLabel -> {
                    if (existingLabel.getId().equals(labelToUpdate.getId())) {
                        return labelToUpdate;
                    }
                    return existingLabel;
                })
                .collect(Collectors.toList());
        writeLabelsToFile(updatedList);
        return labelToUpdate;
    }

    @Override
    public void deleteById(Long id) {
        List<Label> currentLabels = getAllLabelsInternal();
        currentLabels.forEach(label -> {
            if (label.getId().equals(id)) {
                label.setStatus(Status.DELETED);
            }
        });
        writeLabelsToFile(currentLabels);
    }

}
