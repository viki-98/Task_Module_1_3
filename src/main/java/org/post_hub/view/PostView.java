package org.post_hub.view;

import org.post_hub.controller.LabelController;
import org.post_hub.controller.PostController;
import org.post_hub.model.Post;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PostView {
    private final PostController postController;
    private final LabelController labelController; // Needed to show available labels
    private final Scanner scanner = new Scanner(System.in);

    public PostView(PostController postController, LabelController labelController) {
        this.postController = postController;
        this.labelController = labelController;
    }

    public void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Меню управления Постами ---");
            System.out.println("1. Создать новый пост");
            System.out.println("2. Показать все посты");
            System.out.println("3. Найти пост по ID");
            System.out.println("4. Обновить пост");
            System.out.println("5. Удалить пост");
            System.out.println("6. Вернуться в главное меню");
            System.out.println("---------------------------------");
            System.out.print("Выберите опцию: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": createPost(); break;
                case "2": showAllPosts(); break;
                case "3": showPostById(); break;
                case "4": updatePost(); break;
                case "5": deletePost(); break;
                case "6": running = false; break;
                default: System.out.println("Неверный ввод, попробуйте снова."); break;
            }
        }
    }

    private void createPost() {
        System.out.println("Доступные метки:");
        labelController.getAllLabels().forEach(System.out::println);

        System.out.print("Введите ID меток через запятую (например: 1,3): ");
        String labelsInput = scanner.nextLine();
        List<Long> labelIds;
        try {
            labelIds = Arrays.stream(labelsInput.split(","))
                    .map(String::trim)
                    .map(Long::parseLong)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID меток должны быть числами, разделенными запятой.");
            return;
        }

        System.out.print("Введите содержимое поста: ");
        String content = scanner.nextLine();

        Post newPost = postController.createPost(content, labelIds);
        System.out.println("Пост успешно создан: " + newPost);
    }

    private void showAllPosts() {
        System.out.println("Список всех постов:");
        postController.getAllPosts().forEach(System.out::println);
    }

    private void showPostById() {
        System.out.print("Введите ID поста: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            Post post = postController.getPostById(id);
            if (post != null) {
                System.out.println("Найден пост: " + post);
            } else {
                System.out.println("Пост с ID " + id + " не найден.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }

    private void updatePost() {
        System.out.print("Введите ID поста для обновления: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());

            System.out.println("Доступные метки:");
            labelController.getAllLabels().forEach(System.out::println);
            System.out.print("Введите новый список ID меток через запятую: ");
            String labelsInput = scanner.nextLine();
            List<Long> newLabelIds = Arrays.stream(labelsInput.split(","))
                    .map(String::trim)
                    .map(Long::parseLong)
                    .collect(Collectors.toList());

            System.out.print("Введите новое содержимое поста: ");
            String newContent = scanner.nextLine();

            Post updatedPost = postController.updatePost(id, newContent, newLabelIds);
            if (updatedPost != null) {
                System.out.println("Пост успешно обновлен: " + updatedPost);
            } else {
                System.out.println("Пост с ID " + id + " не найден.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }

    private void deletePost() {
        System.out.print("Введите ID поста для удаления: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            postController.deletePost(id);
            System.out.println("Пост с ID " + id + " был помечен как удаленный.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }
}
