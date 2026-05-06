package uz.aut.pmc.trainroom.strategy;

import uz.aut.pmc.trainroom.Target;
import uz.aut.pmc.trainroom.Weapon;
import uz.aut.pmc.service.GameController;

public interface GameStrategy {
    void update(Target target, double delta, GameController controller);

    double calculateFinalX(double mouseX);
    double calculateFinalY(double mouseY);
    String getModeName();
    Weapon getWeapon();
}