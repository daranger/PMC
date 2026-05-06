package uz.aut.pmc.service;

import uz.aut.pmc.trainroom.Target;
import uz.aut.pmc.trainroom.strategy.GameStrategy;
import uz.aut.pmc.repository.StatsRepository;
import uz.aut.pmc.trainroom.strategy.JitterMode;

public class GameController {
    private int shotsFired = 0;
    private int totalScore = 0;
    private final int MAX_SHOTS = 10;
    private String playerName;

    private ShootingService shootingService = new ShootingService();
    private StatsRepository statsRepository = new StatsRepository();
    private GameStrategy currentMode;

    public GameController(GameStrategy mode, String playerName) {
        this.currentMode = mode;
        this.playerName = playerName;
    }

    public void handleShot(double finalX, double finalY, Target target) {
        if (shotsFired >= MAX_SHOTS) {
            System.out.println("Action denied: Game already ended.");
            return;
        }

        double centerX = target.getLayoutX() + 100;
        double centerY = target.getLayoutY() + 100;

        int points = shootingService.calculateScore(finalX, finalY, centerX, centerY);
        totalScore += points;
        shotsFired++;

        System.out.println("Shot #" + shotsFired + " at: [" + (int) finalX + ", " + (int) finalY + "]");
        System.out.println("Target Center: [" + (int) centerX + ", " + (int) centerY + "] | Points: " + points);

        if (shotsFired == MAX_SHOTS) {
            if (!(currentMode instanceof JitterMode)) {
                statsRepository.saveRecord(playerName, totalScore, currentMode.getModeName());
                System.out.println("Record saved to repository.");
            } else {
                System.out.println("JitterMode results are not saved to Leaderboard.");
            }

            System.out.println("--- GAME OVER ---");
            System.out.println("Player: " + playerName);
            System.out.println("Final Score: " + totalScore);
            System.out.println("Record saved to repository.");
        }
    }

    public int getTotalScore() {
        return totalScore;
    }

    public int getShotsLeft() {
        return MAX_SHOTS - shotsFired;
    }
}