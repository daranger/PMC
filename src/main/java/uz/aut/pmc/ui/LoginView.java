package uz.aut.pmc.ui;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import uz.aut.pmc.controller.WindowManager;
import uz.aut.pmc.security.AuthService;
import uz.aut.pmc.security.User;

import java.util.Objects;

public class LoginView {
    private VBox root = new VBox(15);
    private final AuthService authService = new AuthService();

    public LoginView(Stage stage) {
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #2c3e50;");

        Label title = new Label("PMC HAWK | SECURE LOGIN");
        stage.getIcons().add(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/target.png"))));
        title.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Login...");
        usernameField.setMaxWidth(220);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password...");
        passwordField.setMaxWidth(220);

        Button loginBtn = new Button("SIGN IN");
        loginBtn.setMinWidth(220);
        loginBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold;");

        loginBtn.setOnAction(e -> {
            String login = usernameField.getText().trim();
            String pass = passwordField.getText().trim();


            User user = authService.login(login, pass);

            if (user != null) {
                WindowManager.getInstance().handleAuthSuccess(user);
            } else {
                title.setText("ACCESS DENIED: RETRY");
                title.setStyle("-fx-text-fill: #f1c40f; -fx-font-size: 16px;");
            }
        });

        usernameField.setOnAction(e -> loginBtn.fire());
        passwordField.setOnAction(e -> loginBtn.fire());

        root.getChildren().addAll(title, usernameField, passwordField, loginBtn);
    }

    public VBox getRoot() {
        return root;
    }
}