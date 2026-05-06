package uz.aut.pmc.trainroom;

public class SimpleTarget extends Target {
    @Override public void onHit() { System.out.println("Hit!"); }
    @Override
    public void move(double bw, double bh) {}
}