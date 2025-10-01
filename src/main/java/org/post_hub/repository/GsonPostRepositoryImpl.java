package org.post_hub.repository;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.post_hub.model.Post;
import org.post_hub.model.Status;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class GsonPostRepositoryImpl implements PostRepository{
    private final Path POSTS_FILE_PATH = Paths.get("src/main/resources/posts.json");
    private final Gson gson = new Gson();

    private List<Post> getAllPostsInternal() {
        try {
            String json = Files.readString(POSTS_FILE_PATH);
            Type targetClassType = new TypeToken<List<Post>>() {}.getType();
            return gson.fromJson(json, targetClassType);
        } catch (IOException e) {
            return Collections.emptyList();
        }
    }

    private void writePostsToFile(List<Post> posts) {
        try {
            String json = gson.toJson(posts);
            Files.writeString(POSTS_FILE_PATH, json);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Long generateNewId(List<Post> posts) {
        return posts.stream().mapToLong(Post::getId).max().orElse(0L) + 1;
    }


    @Override
    public Post getById(Long id) {
        return getAllPostsInternal().stream()
                .filter(post -> post.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Post> getAll() {
        return getAllPostsInternal().stream()
                .filter(post -> post.getStatus() == Status.ACTIVE)
                .collect(Collectors.toList());
    }

    @Override
    public Post save(Post postToSave) {
        List<Post> currentPosts = getAllPostsInternal();

        if (currentPosts == null) {
            currentPosts = new java.util.ArrayList<>();
        }

        postToSave.setId(generateNewId(currentPosts));
        currentPosts.add(postToSave);
        writePostsToFile(currentPosts);
        return postToSave;
    }

    @Override
    public Post update(Post postToUpdate) {
        List<Post> currentPosts = getAllPostsInternal();
        List<Post> updatedList = currentPosts.stream()
                .map(existingPost -> {
                    if (existingPost.getId().equals(postToUpdate.getId())) {
                        return postToUpdate;
                    }
                    return existingPost;
                })
                .collect(Collectors.toList());
        writePostsToFile(updatedList);
        return postToUpdate;
    }

    @Override
    public void deleteById(Long id) {
        List<Post> currentPosts = getAllPostsInternal();
        currentPosts.forEach(post -> {
            if (post.getId().equals(id)) {
                post.setStatus(Status.DELETED);
            }
        });
        writePostsToFile(currentPosts);
    }
}
