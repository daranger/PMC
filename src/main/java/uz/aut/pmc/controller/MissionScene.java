package uz.aut.pmc.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import uz.aut.pmc.security.User;
import uz.aut.pmc.service.MissionService;
import uz.aut.pmc.model.Transport;
import uz.aut.pmc.ui.MenuView;
import uz.aut.pmc.config.AppConfig;
import uz.aut.pmc.model.SecurityDepartment;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

public class MissionScene {
    private VBox root;
    private final User user;
    private final MissionService missionService;
    private final AppConfig config = new AppConfig();
    private final SecurityDepartment dept = new SecurityDepartment();

    public MissionScene(User user, MissionService missionService) {
        this.user = user;
        this.missionService = missionService;
        initUI();
    }

    private void initUI() {
        root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: "+AppConfig.BACKGROUND_COLOR+"; -fx-padding: 30;");

        Label title = new Label("STRATEGIC HUB | COMMANDER: " + user.getUsername().toUpperCase());
        title.setStyle("-fx-text-fill: #3498db; -fx-font-size: 20px; -fx-font-weight: bold;");

        TextArea logArea = new TextArea();
        logArea.setEditable(false);
        logArea.setPrefHeight(350);
        logArea.setStyle("-fx-control-inner-background: #1a252f; -fx-text-fill: #2ecc71; -fx-font-family: 'Consolas';");

        Button startMissionBtn = new Button("1 - Generate Combat Mission");
        styleBtn(startMissionBtn);
        startMissionBtn.setOnAction(e -> playMissionAnimation(logArea));

        Button transportBtn = new Button("2 - Tactical Transport Status");
        styleBtn(transportBtn);
        transportBtn.setOnAction(e -> {
            logArea.clear();
            logArea.appendText("> LOADING TRANSPORT REPOSITORY...\n");
            List<Transport> transports = config.loadTransports();
            if (transports != null && !transports.isEmpty()) {
                for (Transport t : transports) {
                    logArea.appendText("- UNIT: " + t.getName() + " [READY]\n");
                }
            } else {
                logArea.appendText("> WARNING: No transport data found.\n");
            }
        });


        Button analyzeBtn = new Button("3 - Department Analytics & Debug");
        styleBtn(analyzeBtn);
        analyzeBtn.setOnAction(e -> captureServiceLogs(() -> missionService.analyzeDepartment(dept), logArea));


        Button trainingBtn = new Button("Enter Shooting Range");
        trainingBtn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
        trainingBtn.setMinWidth(300);
        trainingBtn.setOnAction(e -> {
            Stage currentStage = (Stage) trainingBtn.getScene().getWindow();
            MenuView menu = new MenuView(currentStage, user.getUsername());
            currentStage.setScene(new Scene(menu.getRoot(), 800, 600));
        });

        root.getChildren().addAll(title, startMissionBtn, transportBtn, analyzeBtn, logArea, trainingBtn);
    }


    private void captureServiceLogs(Runnable action, TextArea logArea) {
        logArea.clear();
        logArea.appendText("> STARTING SYSTEM DIAGNOSTICS...\n");

        PrintStream oldOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try (PrintStream newOut = new PrintStream(baos)) {
            System.setOut(newOut);


            action.run();


            if (dept == null) throw new NullPointerException("Department data is missing.");

        } catch (NullPointerException e) {
            logArea.appendText("!! CATCH 1: Null Object Access - " + e.getMessage() + "\n");
        } catch (IndexOutOfBoundsException e) {
            logArea.appendText("!! CATCH 2: Memory Index Error - " + e.getMessage() + "\n");
        } catch (Exception e) {
            logArea.appendText("!! CATCH 3: General System Fault - " + e.getMessage() + "\n");
        } finally {
            System.setOut(oldOut);
            String output = baos.toString();
            logArea.appendText(output.isEmpty() ? "> DIAGNOSTICS COMPLETE (NO LOGS).\n" : output);
            logArea.appendText("\n> RECOVERY SYSTEM: ONLINE.");
        }
    }

    private void playMissionAnimation(TextArea logArea) {
        logArea.clear();
        String[] frames = {
                "> DEPLOYING UNITS...\n\n   🚁\n\n\n\n__________🚜___",
                "> DEPLOYING UNITS...\n\n       🚁\n\n\n\n______________🚜",
                "> DEPLOYING UNITS...\n\n               🚁\n\n\n\n__________________🚜",
                "> DEPLOYING UNITS...\n\n                       🚁\n\n\n\n__________________________🚜"
        };

        Timeline timeline = new Timeline();
        for (int i = 0; i < frames.length; i++) {
            int idx = i;
            KeyFrame kf = new KeyFrame(Duration.millis(400 * i), e -> logArea.setText(frames[idx]));
            timeline.getKeyFrames().add(kf);
        }
        timeline.setOnFinished(e -> {
            logArea.appendText("\n\n> MISSION START SUCCESSFUL!");
            logArea.appendText("\n> CURRENT RISK: " + (dept.getRiskFactor() * 100) + "%");
            logArea.appendText("\n> CURRENT BUDGET: $" + dept.getBudget());
        });
        timeline.play();
    }

    private void styleBtn(Button btn) {
        btn.setMinWidth(300);
        btn.setStyle(AppConfig.BTN_STYLE);
    }

    public VBox getView() {
        return root;
    }
}