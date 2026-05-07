package uz.aut.pmc.trainroom.strategy;

import uz.aut.pmc.trainroom.Target;
import uz.aut.pmc.trainroom.Weapon;
import uz.aut.pmc.trainroom.Glock;
import uz.aut.pmc.service.GameController;

public class MovingMode implements GameStrategy {
    private double dx = 3.0; // Initial speed
    private final Weapon weapon = new Glock();

    @Override
    public void update(Target t, double delta, GameController controller) {
        if (controller.getShotsLeft() <= 0) {
            return;
        }

        t.setLayoutX(t.getLayoutX() + dx);

        if (t.getLayoutX() > 600 || t.getLayoutX() < 0) {
            dx *= -1; // Reverse direction
        }
    }

    @Override
    public Weapon getWeapon() {
        return this.weapon;
    }

    @Override public double calculateFinalX(double x) { return x; }
    @Override public double calculateFinalY(double y) { return y; }
    @Override public String getModeName() { return "Moving Target"; }
}