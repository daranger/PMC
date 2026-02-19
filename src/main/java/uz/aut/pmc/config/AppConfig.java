package uz.aut.pmc.config;

import uz.aut.pmc.model.Department;
import uz.aut.pmc.model.Transport;

import java.util.ArrayList;
import java.util.List;

public class AppConfig {

    public static final String PMC_CONTROL_PANEL = """
            
            Mission Control Menu
            1 - Start mission
            2 - Show all transports
            3 - Process transports
            4 - Analyze department
            5 - Calculate total speed
            0 - Exit
            
            """;

    public static final double MIN_BUDGET = 100000;
    public static final double HIGH_RISK = 0.8;
    public static final double HIGH_RISK_RATE = 85;
    public static final short MAX_STAFF_THRESHOLD = 40;
    public static final int MIN_VEHICLES_FOR_NIGHT_SHIFT = 5;
    public static final double TOP_BUDGET_THRESHOLD = 300000;
    public static final byte HIGH_PRIORITY_LEVEL = 2;
    public static final short MIN_STAFF_FOR_TRAINING = 20;
    public static final float MIN_TRAINING_HOURS = 200;
    public static final double HIGH_FUEL_CONSUMPTION = 200;
    public static final int MIN_VEHICLES_HEAVY_USAGE = 10;

    public static final int MIN_MISSIONS_EXPERIENCED = 100;


    public List<Transport> loadTransports() {

        List<Transport> transports = new ArrayList<>();

        transports.add(new Transport("Helicopter", 250));
        transports.add(new Transport("Jeep", 120));
        transports.add(new Transport("Boat", 80));
        transports.add(new Transport("Truck", 100));
        return transports;
    }

    public Department loadDepartment() {
        return new Department();
    }
}
