package uz.aut.pmc.trainroom;

import javafx.scene.Parent;

public abstract class Target extends Parent {
    public double getX() {
        return getLayoutX();
    }

    public void setX(double x) {
        setLayoutX(x);
    }

    public double getY() {
        return getLayoutY();
    }

    public void setY(double y) {
        setLayoutY(y);
    }

    public abstract void onHit();

    public abstract void move(double bw, double bh);
}