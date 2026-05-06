package uz.aut.pmc.ui.components;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class TargetView extends StackPane {
    public TargetView() {
        for (int i = 0; i < 10; i++) {
            Circle circle = new Circle(100 - i * 10);
            circle.setFill(i % 2 == 0 ? Color.WHITE : Color.BLACK);
            circle.setStroke(Color.RED);
            this.getChildren().add(circle);
        }
        this.getChildren().add(new Circle(5, Color.RED));
    }
}