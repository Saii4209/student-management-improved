package com.example.test_student_management.app;

import com.example.test_student_management.factory.AuthWindowFactory;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class StudentApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        stage.setScene(AuthWindowFactory.createLoginScene());
        stage.setTitle("Student Management System – Login");
        stage.setMinWidth(440);
        stage.setMinHeight(540);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
