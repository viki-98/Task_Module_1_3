package org.post_hub.view;

import org.post_hub.controller.LabelController;
import org.post_hub.model.Label;

import java.util.Scanner;

public class LabelView {
    private final LabelController labelController;
    private final Scanner scanner = new Scanner(System.in);

    public LabelView(LabelController labelController) {
        this.labelController = labelController;
    }

    public void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Меню управления Метками ---");
            System.out.println("1. Создать новую метку");
            System.out.println("2. Показать все метки");
            System.out.println("3. Найти метку по ID");
            System.out.println("4. Обновить метку");
            System.out.println("5. Удалить метку");
            System.out.println("6. Вернуться в главное меню");
            System.out.println("---------------------------------");
            System.out.print("Выберите опцию: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": createLabel(); break;
                case "2": showAllLabels(); break;
                case "3": showLabelById(); break;
                case "4": updateLabel(); break;
                case "5": deleteLabel(); break;
                case "6": running = false; break;
                default: System.out.println("Неверный ввод, попробуйте снова."); break;
            }
        }
    }

    private void createLabel() {
        System.out.print("Введите имя метки: ");
        String name = scanner.nextLine();
        Label newLabel = labelController.createLabel(name);
        System.out.println("Метка успешно создана: " + newLabel);
    }

    private void showAllLabels() {
        System.out.println("Список всех меток:");
        labelController.getAllLabels().forEach(System.out::println);
    }

    private void showLabelById() {
        System.out.print("Введите ID метки: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            Label label = labelController.getLabelById(id);
            if (label != null) {
                System.out.println("Найдена метка: " + label);
            } else {
                System.out.println("Метка с ID " + id + " не найдена.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }

    private void updateLabel() {
        System.out.print("Введите ID метки для обновления: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            System.out.print("Введите новое имя метки: ");
            String newName = scanner.nextLine();
            Label updatedLabel = labelController.updateLabel(id, newName);
            if (updatedLabel != null) {
                System.out.println("Метка успешно обновлена: " + updatedLabel);
            } else {
                System.out.println("Метка с ID " + id + " не найдена.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }

    private void deleteLabel() {
        System.out.print("Введите ID метки для удаления: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            labelController.deleteLabelById(id);
            System.out.println("Метка с ID " + id + " была помечена как удаленная.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
        }
    }
}
