package com.example.test_student_management.factory;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import java.io.IOException;

public final class AuthWindowFactory {
    private static final String CSS = "/com/example/test_student_management/css/dark-theme.css";

    private AuthWindowFactory() {}

    public static Scene createLoginScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                AuthWindowFactory.class.getResource("/com/example/test_student_management/login-view.fxml"));
        Scene scene = new Scene(loader.load(), 460, 540);
        scene.getStylesheets().add(AuthWindowFactory.class.getResource(CSS).toExternalForm());
        return scene;
    }

    public static Scene createSignUpScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                AuthWindowFactory.class.getResource("/com/example/test_student_management/signup-view.fxml"));
        Scene scene = new Scene(loader.load(), 460, 600);
        scene.getStylesheets().add(AuthWindowFactory.class.getResource(CSS).toExternalForm());
        return scene;
    }
}
