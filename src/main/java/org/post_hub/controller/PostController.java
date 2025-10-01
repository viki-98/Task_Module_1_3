package org.post_hub.controller;

import org.post_hub.model.Label;
import org.post_hub.model.Post;
import org.post_hub.model.Status;
import org.post_hub.repository.LabelRepository;
import org.post_hub.repository.PostRepository;

import java.util.List;
import java.util.stream.Collectors;

public class PostController {
    private final PostRepository postRepository;
    private final LabelRepository labelRepository;

    public PostController(PostRepository postRepository, LabelRepository labelRepository) {
        this.postRepository = postRepository;
        this.labelRepository = labelRepository;
    }

    public Post createPost(String content, List<Long> labelIds) {
        Post newPost = new Post();
        newPost.setContent(content);
        newPost.setStatus(Status.ACTIVE);

        List<Label> labels = labelIds.stream()
                .map(labelRepository::getById)
                .collect(Collectors.toList());
        newPost.setLabels(labels);

        return postRepository.save(newPost);
    }

    public Post getPostById(Long id) {
        return postRepository.getById(id);
    }

    public List<Post> getAllPosts() {
        return postRepository.getAll();
    }

    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }

    public Post updatePost(Long id, String newContent, List<Long> newLabelIds) {
        Post existingPost = postRepository.getById(id);
        if (existingPost != null) {
            existingPost.setContent(newContent);
            List<Label> newLabels = newLabelIds.stream()
                    .map(labelRepository::getById)
                    .collect(Collectors.toList());
            existingPost.setLabels(newLabels);
            return postRepository.update(existingPost);
        }
        return null;
    }
}
