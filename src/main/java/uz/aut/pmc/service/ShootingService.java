package uz.aut.pmc.service;

public class ShootingService {
    private static final double MAX_RADIUS = 100.0;
    private static final double RING_WIDTH = 10.0;

    public int calculateScore(double shotX, double shotY, double targetX, double targetY) {
        double distance = Math.hypot(targetX - shotX, targetY - shotY);

        if (distance > 100.0) return 0;

        int ring = (int) Math.ceil(distance / 10.0);

        if (ring == 0) ring = 1;
        return 11 - ring;
    }
}