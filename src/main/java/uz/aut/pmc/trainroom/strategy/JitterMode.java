package uz.aut.pmc.trainroom.strategy;

import uz.aut.pmc.trainroom.Target;
import uz.aut.pmc.trainroom.Weapon;
import uz.aut.pmc.service.GameController;

public class JitterMode implements GameStrategy {
    private final Weapon weapon;
    private double time = 0;

    public JitterMode(Weapon weapon) {
        this.weapon = weapon;
    }

    @Override
    public void update(Target t, double delta, GameController controller) {
        // Jitter mode doesn't move the target, so we leave this empty
    }

    @Override
    public Weapon getWeapon() {
        return this.weapon;
    }

    @Override
    public double calculateFinalX(double x) {
        return x + (Math.random() - 0.5) * weapon.getShake() * 20;
    }

    @Override
    public double calculateFinalY(double y) {
        return y + (Math.random() - 0.5) * weapon.getShake() * 20;
    }

    @Override
    public String getModeName() {
        return "Shaky Hands";
    }
}