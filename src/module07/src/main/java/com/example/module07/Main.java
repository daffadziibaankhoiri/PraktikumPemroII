package com.example.module07;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("main-view.fxml"));
        Scene scene = new Scene(loader.load(), 700, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("PRAKTIKUM7");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
