package uz.aut.pmc.trainroom;

import javafx.scene.media.AudioClip;

public abstract class Weapon {
    protected String name;
    protected double shakeIntensity;
    protected String soundPath;

    public Weapon(String name, double shakeIntensity, String soundPath) {
        this.name = name;
        this.shakeIntensity = shakeIntensity;
        this.soundPath = soundPath;
    }

    public void playShotSound() {
        try {
            var res = getClass().getResource(soundPath);
            if (res == null) {
                System.out.println("Audio Error: Resource not found at " + soundPath);
                return;
            }

            AudioClip shot = new AudioClip(res.toExternalForm());
            shot.play();
            System.out.println("Sound played: " + soundPath);

        } catch (Exception e) {
            System.out.println("Media Player Error: " + e.getMessage());
        }
    }

    public double getShake() {
        return shakeIntensity;
    }
}