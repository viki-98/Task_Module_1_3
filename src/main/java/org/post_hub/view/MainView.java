package org.post_hub.view;

import org.post_hub.controller.LabelController;
import org.post_hub.controller.PostController;
import org.post_hub.controller.WriterController;

import java.util.Scanner;

public class MainView {
    private final LabelController labelController;
    private final PostController postController;
    private final WriterController writerController;
    private final LabelView labelView;
    private final PostView postView;
    private final WriterView writerView;
    private final Scanner scanner = new Scanner(System.in);

    public MainView(LabelController labelController, PostController postController, WriterController writerController) {
        this.labelController = labelController;
        this.postController = postController;
        this.writerController = writerController;
        this.labelView = new LabelView(labelController);
        this.postView = new PostView(postController, labelController);
        this.writerView = new WriterView(writerController, labelController);
    }

    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("===================================");
            System.out.println("Главное меню:");
            System.out.println("1. Управление Метками (Labels)");
            System.out.println("2. Управление Постами (Posts)");
            System.out.println("3. Управление Писателями (Writers)");
            System.out.println("4. Выход");
            System.out.println("===================================");
            System.out.print("Выберите опцию: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    labelView.show();
                    System.out.println("...меню меток (в разработке)...");
                    break;
                case "2":
                    postView.show();
                    System.out.println("...меню постов (в разработке)...");
                    break;
                case "3":
                    writerView.show();
                    System.out.println("...меню писателей (в разработке)...");
                    break;
                case "4":
                    running = false;
                    System.out.println("Программа завершена.");
                    break;
                default:
                    System.out.println("Неверный ввод, попробуйте снова.");
                    break;
            }
        }
    }
}
