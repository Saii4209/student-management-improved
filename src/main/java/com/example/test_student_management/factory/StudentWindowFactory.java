package com.example.test_student_management.factory;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import java.io.IOException;

public final class StudentWindowFactory {
    private static final String CSS = "/com/example/test_student_management/css/dark-theme.css";

    private StudentWindowFactory() {}

    public static Scene createScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                StudentWindowFactory.class.getResource("/com/example/test_student_management/student-view.fxml"));
        Scene scene = new Scene(loader.load(), 1060, 720);
        scene.getStylesheets().add(StudentWindowFactory.class.getResource(CSS).toExternalForm());
        return scene;
    }
}
