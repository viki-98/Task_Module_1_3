package org.post_hub.controller;

import org.post_hub.model.Post;
import org.post_hub.model.Status;
import org.post_hub.model.Writer;
import org.post_hub.repository.PostRepository;
import org.post_hub.repository.WriterRepository;

import java.util.Collections;
import java.util.List;

public class WriterController {
    private final WriterRepository writerRepository;
    private final PostRepository postRepository;

    public WriterController(WriterRepository writerRepository, PostRepository postRepository) {
        this.writerRepository = writerRepository;
        this.postRepository = postRepository;
    }

    public Writer createWriter(String firstName, String lastName) {
        Writer newWriter = new Writer();
        newWriter.setFirstName(firstName);
        newWriter.setLastName(lastName);
        newWriter.setPosts(Collections.emptyList());
        newWriter.setStatus(Status.ACTIVE);
        return writerRepository.save(newWriter);
    }

    public Writer getWriterById(Long id) {
        return writerRepository.getById(id);
    }

    public List<Writer> getAllWriters() {
        return writerRepository.getAll();
    }

    public Writer addPostToWriter(Long writerId, Post post) {
        Writer writer = writerRepository.getById(writerId);
        if (writer != null) {
            Post savedPost = postRepository.save(post);
            writer.getPosts().add(savedPost);
            return writerRepository.update(writer);
        }
        return null;
    }

    public void deleteWriter(Long id) {
        writerRepository.deleteById(id);
    }
}
