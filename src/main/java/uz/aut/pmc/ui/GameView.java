package uz.aut.pmc.ui;

import javafx.animation.AnimationTimer;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.ImageCursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import uz.aut.pmc.trainroom.SimpleTarget;
import uz.aut.pmc.trainroom.Target;
import uz.aut.pmc.trainroom.strategy.GameStrategy;
import uz.aut.pmc.service.GameController;
import uz.aut.pmc.ui.components.TargetView;

import java.util.Objects;

public class GameView {
    private Pane gamePane = new Pane();
    private VBox root = new VBox(10);
    private TargetView visualTarget = new TargetView();
    private Target targetModel = new SimpleTarget();
    private GameController controller;
    private Label infoLabel = new Label();

    private AnimationTimer gameLoop;
    private ImageCursor customCursor;
    private String playerName;

    public GameView(Stage stage, GameStrategy selectedMode, String playerName) {
        this.playerName = playerName;
        this.controller = new GameController(selectedMode, playerName);

        updateInfoLabel();

        try {
            Image img = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/crosshair.png")));
            customCursor = new ImageCursor(img, img.getWidth() / 2, img.getHeight() / 2);
            root.setCursor(customCursor);
        } catch (Exception e) {
            root.setCursor(Cursor.CROSSHAIR);
        }

        gamePane.setPrefSize(800, 500);
        gamePane.setStyle("-fx-background-color: #ecf0f1; -fx-border-color: black;");

        targetModel.setX(300);
        targetModel.setY(150);
        visualTarget.setMouseTransparent(true);
        gamePane.getChildren().add(visualTarget);

        visualTarget.layoutXProperty().bind(targetModel.layoutXProperty());
        visualTarget.layoutYProperty().bind(targetModel.layoutYProperty());

        HBox controls = new HBox(15);
        controls.setAlignment(Pos.CENTER);

        Button backBtn = new Button("Back to Menu");
        backBtn.setOnAction(e -> {
            stopGame();
            stage.setScene(new Scene(new MenuView(stage, playerName).getRoot(), 800, 600));
        });

        Button resetBtn = new Button("Reset Game");
        resetBtn.setOnAction(e -> {
            stopGame();
            stage.setScene(new Scene(new GameView(stage, selectedMode, playerName).getRoot(), 800, 600));
        });

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");
        logoutBtn.setOnAction(e -> {
            stopGame();
            System.out.println("Player " + playerName + " logged out");
            stage.setScene(new Scene(new LoginView(stage).getRoot(), 800, 600));
        });

        controls.getChildren().addAll(infoLabel, backBtn, resetBtn, logoutBtn);
        root.getChildren().addAll(controls, gamePane);

        gamePane.setOnMouseClicked(e -> {
            if (controller.getShotsLeft() <= 0) return;

            selectedMode.getWeapon().playShotSound();
            double fX = selectedMode.calculateFinalX(e.getX());
            double fY = selectedMode.calculateFinalY(e.getY());

            int pointsBefore = controller.getTotalScore();
            controller.handleShot(fX, fY, targetModel);
            int pointsGained = controller.getTotalScore() - pointsBefore;

            Circle hole = new Circle(3, Color.BROWN);

            if (pointsGained > 0) {
                double offsetX = fX - (targetModel.getX() + 100);
                double offsetY = fY - (targetModel.getY() + 100);
                hole.setTranslateX(offsetX);
                hole.setTranslateY(offsetY);
                visualTarget.getChildren().add(hole);
            } else {
                hole.setCenterX(fX);
                hole.setCenterY(fY);
                gamePane.getChildren().add(hole);
                hole.toBack();
            }

            updateInfoLabel();

            if (controller.getShotsLeft() <= 0) {
                root.setCursor(Cursor.DEFAULT);
                System.out.println("Final score for " + playerName + ": " + controller.getTotalScore());
            }
        });

        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                selectedMode.update(targetModel, 0.016, controller);
            }
        };
        gameLoop.start();
    }

    private void updateInfoLabel() {
        infoLabel.setText(String.format("Player: %s | Score: %d | Shots: %d",
                playerName, controller.getTotalScore(), controller.getShotsLeft()));
    }

    private void stopGame() {
        if (gameLoop != null) {
            gameLoop.stop();
        }
        root.setCursor(Cursor.DEFAULT);
    }

    public VBox getRoot() {
        return root;
    }
}