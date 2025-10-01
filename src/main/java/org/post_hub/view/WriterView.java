package org.post_hub.view;

import org.post_hub.controller.LabelController;
import org.post_hub.controller.WriterController;
import org.post_hub.model.Label;
import org.post_hub.model.Post;
import org.post_hub.model.Status;
import org.post_hub.model.Writer;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class WriterView {
    private final WriterController writerController;
    private final LabelController labelController; // Нужен для создания постов
    private final Scanner scanner = new Scanner(System.in);

    public WriterView(WriterController writerController, LabelController labelController) {
        this.writerController = writerController;
        this.labelController = labelController;
    }

    public void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Меню управления Писателями ---");
            System.out.println("1. Создать нового писателя");
            System.out.println("2. Показать всех писателей");
            System.out.println("3. Найти писателя по ID (с постами)");
            System.out.println("4. Добавить пост писателю");
            System.out.println("5. Удалить писателя");
            System.out.println("6. Вернуться в главное меню");
            System.out.println("-----------------------------------");
            System.out.print("Выберите опцию: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": createWriter(); break;
                case "2": showAllWriters(); break;
                case "3": showWriterById(); break;
                case "4": addPostToWriter(); break;
                case "5": deleteWriter(); break;
                case "6": running = false; break;
                default: System.out.println("Неверный ввод, попробуйте снова."); break;
            }
        }
    }

    private void createWriter() {
        System.out.print("Введите имя писателя: ");
        String firstName = scanner.nextLine();
        System.out.print("Введите фамилию писателя: ");
        String lastName = scanner.nextLine();
        Writer newWriter = writerController.createWriter(firstName, lastName);
        System.out.println("Писатель успешно создан: " + newWriter);
    }

    private void showAllWriters() {
        System.out.println("Список всех писателей:");
        writerController.getAllWriters().forEach(System.out::println);
    }

    private void showWriterById() {
        System.out.print("Введите ID писателя: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            Writer writer = writerController.getWriterById(id);
            if (writer != null) {
                System.out.println("Найден писатель: " + writer);
                System.out.println("Его посты:");
                writer.getPosts().forEach(post -> System.out.println("  - " + post));
            } else {
                System.out.println("Писатель с ID " + id + " не найден.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }

    private void addPostToWriter() {
        System.out.print("Введите ID писателя, которому хотите добавить пост: ");
        try {
            Long writerId = Long.parseLong(scanner.nextLine());
            if (writerController.getWriterById(writerId) == null) {
                System.out.println("Писатель с таким ID не найден.");
                return;
            }

            System.out.println("Создание нового поста для писателя...");
            System.out.println("Доступные метки:");
            labelController.getAllLabels().forEach(System.out::println);
            System.out.print("Введите ID меток через запятую: ");
            String labelsInput = scanner.nextLine();
            List<Long> labelIds = Arrays.stream(labelsInput.split(","))
                    .map(String::trim)
                    .map(Long::parseLong)
                    .collect(Collectors.toList());

            List<Label> labels = labelIds.stream()
                    .map(labelController::getLabelById)
                    .collect(Collectors.toList());

            System.out.print("Введите содержимое поста: ");
            String content = scanner.nextLine();

            Post newPost = new Post();
            newPost.setContent(content);
            newPost.setLabels(labels);
            newPost.setStatus(Status.ACTIVE);

            Writer updatedWriter = writerController.addPostToWriter(writerId, newPost);
            System.out.println("Пост успешно добавлен. Обновленный писатель: " + updatedWriter);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }

    private void deleteWriter() {
        System.out.print("Введите ID писателя для удаления: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            writerController.deleteWriter(id);
            System.out.println("Писатель с ID " + id + " был помечен как удаленный.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }
}
