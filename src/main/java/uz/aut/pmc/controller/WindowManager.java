package uz.aut.pmc.controller;

import javafx.scene.Scene;
import javafx.stage.Stage;
import uz.aut.pmc.trainroom.Glock;
import uz.aut.pmc.ui.LoginView;
import uz.aut.pmc.ui.GameView;
import uz.aut.pmc.security.User;
import uz.aut.pmc.service.MissionService;
import uz.aut.pmc.trainroom.strategy.JitterMode;

public class WindowManager {
    private static WindowManager instance;
    private Stage primaryStage;
    private User currentUser;
    private final MissionService missionService;

    private WindowManager() {
        this.missionService = new MissionService();
    }

    public static void startApp(Stage stage) {
        getInstance().init(stage);
    }

    public static WindowManager getInstance() {
        if (instance == null) {
            instance = new WindowManager();
        }
        return instance;
    }

    private void init(Stage stage) {
        this.primaryStage = stage;
        showLogin();
    }

    public void showLogin() {
        LoginView loginView = new LoginView(primaryStage);
        Scene scene = new Scene(loginView.getRoot(), 800, 600); // Используем getRoot()
        primaryStage.setTitle("Hawk PMC | Secure Authentication");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void showMissionControl(User user) {
        this.currentUser = user;
        MissionScene missionScene = new MissionScene(user, missionService);
        primaryStage.getScene().setRoot(missionScene.getView());
        primaryStage.setTitle("Hawk PMC | Command Center - " + user.getUsername());
    }

    public void showTrainRoom() {
        if (currentUser == null) return;

        GameView gameView = new GameView(
                primaryStage,
                new JitterMode(new Glock()),
                currentUser.getUsername()
        );

        primaryStage.getScene().setRoot(gameView.getRoot());
        primaryStage.setTitle("Hawk PMC | Training Range - Player: " + currentUser.getUsername());
    }

    public void handleAuthSuccess(User user) {
        this.currentUser = user;
        if ("COMMANDER".equals(user.getRole().getRoleName())) {
            showMissionControl(user);
        } else {
            showTrainRoom();
        }
    }
}