package uz.aut.pmc.controller;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainController extends Application {
    @Override
    public void start(Stage primaryStage) {
        WindowManager.startApp(primaryStage);
    }

    static void main(String[] args) {
        launch(args);
    }
}