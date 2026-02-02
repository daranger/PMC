package uz.aut.pmc.model;

public class Transport {
    private String name;
    private int speed;

    public Transport(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }
    public int getSpeed() {
        return speed;
    }

    public String toString() {
        return "Transport {name='" + name + '\'' + ", speed=" + speed + '}';
    }
}
