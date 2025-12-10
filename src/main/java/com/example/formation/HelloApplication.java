package com.example.formation;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        try {

            FXMLLoader loader = new FXMLLoader(
                    HelloApplication.class.getResource("/com/example/formation/view/main-view.fxml")
            );

            Scene scene = new Scene(loader.load());
            stage.setTitle("Gestion des Étudiants et Formations");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
