package uz.aut.pmc.ui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import uz.aut.pmc.config.AppConfig;
import uz.aut.pmc.security.User;
import uz.aut.pmc.trainroom.Glock;
import uz.aut.pmc.trainroom.strategy.MovingMode;
import uz.aut.pmc.trainroom.strategy.JitterMode;
import uz.aut.pmc.trainroom.Weapon;
import uz.aut.pmc.repository.StatsRepository;
import uz.aut.pmc.controller.MissionScene;
import uz.aut.pmc.security.UserRepository;
import uz.aut.pmc.service.MissionService;
import java.util.List;

public class MenuView {
    private VBox root = new VBox(20);
    private String playerName;
    private StatsRepository statsRepo = new StatsRepository();

    public MenuView(Stage stage, String playerName) {
        this.playerName = playerName;

        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #34495e;");

        Label label = new Label("WELCOME, " + playerName.toUpperCase() + "!");
        label.setStyle("-fx-text-fill: #2ecc71; -fx-font-size: 22px; -fx-font-weight: bold;");

        Label subLabel = new Label("SELECT GAME MODE");
        subLabel.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");

        Button movingModeBtn = new Button("Moving Target Mode");
        styleButton(movingModeBtn);
        movingModeBtn.setOnAction(e -> {
            GameView game = new GameView(stage, new MovingMode(), playerName);
            stage.setScene(new Scene(game.getRoot(), 800, 600));
        });

        Button jitterModeBtn = new Button("Shaky Hands Mode");
        styleButton(jitterModeBtn);
        jitterModeBtn.setOnAction(e -> {
            Weapon myGlock = new Glock();
            GameView game = new GameView(stage, new JitterMode(myGlock), playerName);
            stage.setScene(new Scene(game.getRoot(), 800, 600));
        });

        Button leaderboardBtn = new Button("Leaderboard (TOP 5)");
        styleButton(leaderboardBtn);
        leaderboardBtn.setStyle("-fx-background-color: #f1c40f; -fx-text-fill: "+ AppConfig.BACKGROUND_COLOR +"; -fx-font-weight: bold;");
        leaderboardBtn.setOnAction(e -> showLeaderboard());

        Button exitBtn = new Button("Exit");
        styleButton(exitBtn);
        exitBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        exitBtn.setOnAction(e -> stage.close());

        root.getChildren().addAll(label, subLabel, movingModeBtn, jitterModeBtn, leaderboardBtn, exitBtn);

        if ("commander".equalsIgnoreCase(playerName) || "Roman".equalsIgnoreCase(playerName)) {
            Button backBtn = new Button("Back to Command Center");
            styleButton(backBtn);
            backBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
            backBtn.setOnAction(e -> {
                User userObj = new UserRepository().findByUsername(playerName);
                MissionScene missionScene = new MissionScene(userObj, new MissionService());
                stage.getScene().setRoot(missionScene.getView());
            });
            root.getChildren().add(backBtn);
        }
    }

    private void showLeaderboard() {
        List<String> top5 = statsRepo.getTop5();
        StringBuilder sb = new StringBuilder();
        if (top5.isEmpty()) sb.append("No records found yet.");
        else {
            for (int i = 0; i < top5.size(); i++) sb.append(String.format("%d. %s\n", i + 1, top5.get(i)));
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Leaderboard");
        alert.setHeaderText("🏆 TOP 5 BEST SCORES 🏆");
        alert.setContentText(sb.toString());
        alert.showAndWait();
    }

    private void styleButton(Button btn) {
        btn.setMinWidth(250);
        btn.setMinHeight(40);
        btn.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold;");
    }

    public VBox getRoot() { return root; }
}