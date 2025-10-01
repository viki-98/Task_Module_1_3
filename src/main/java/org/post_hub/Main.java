package org.post_hub;

import org.post_hub.controller.LabelController;
import org.post_hub.controller.PostController;
import org.post_hub.controller.WriterController;
import org.post_hub.repository.*;
import org.post_hub.view.MainView;

public class Main {
    public static void main(String[] args) {
        LabelRepository labelRepository = new GsonLabelRepositoryImpl();
        PostRepository postRepository = new GsonPostRepositoryImpl();
        WriterRepository writerRepository = new GsonWriterRepositoryImpl();

        LabelController labelController = new LabelController(labelRepository);
        PostController postController = new PostController(postRepository, labelRepository);
        WriterController writerController = new WriterController(writerRepository, postRepository);

        MainView mainView = new MainView(labelController, postController, writerController);

        mainView.run();
    }
}