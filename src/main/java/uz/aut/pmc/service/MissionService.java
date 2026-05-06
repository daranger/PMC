package uz.aut.pmc.service;

import uz.aut.pmc.config.AppConfig;
import uz.aut.pmc.model.SecurityDepartment;
import uz.aut.pmc.model.Transport;
import uz.aut.pmc.repository.TransportRepository;
import uz.aut.pmc.security.User;
import uz.aut.pmc.security.ability.MissionCommand;

import java.util.List;

public class MissionService {

    private TransportRepository repository = new TransportRepository();
    private AppConfig config = new AppConfig();

    public void startMission(User user) {
        if (!(user.getRole() instanceof MissionCommand)) {
            throw new RuntimeException("Only commander can start mission");
        }
        MissionCommand commander = (MissionCommand) user.getRole();
        commander.canCreateMission();
    }
    public void initTransports() {
        List<Transport> transports = config.loadTransports();
        for (Transport t : transports) {
            repository.save(t);
        }
<<<<<<< HEAD
    }

    public void startMission(User user) {

        if (!user.getRole().canCreateMission()) {
            throw new RuntimeException("Only commander can start mission");
        }

        SecurityDepartment department = config.loadDepartment();
=======
        Department department = config.loadDepartment();
>>>>>>> 167934b1ac419a84ace62bfb1b3228cdf2511aae
        analyzeDepartment(department);

        System.out.println("All transports:");
        for (Transport t : repository.findAll()) {
            System.out.println(t);
        }
        processTransports();
        int totalSpeed = calculateTotalSpeed(0, 0);
        System.out.println("Total speed of all transports (recursion): " + totalSpeed);
    }

    public void analyzeDepartment(SecurityDepartment d) {
        if (d.isActive() && d.getBudget() > AppConfig.MIN_BUDGET) {
            System.out.println("Department is active and has enough budget");
        }

        if (d.getStaffCount() > AppConfig.MAX_STAFF_THRESHOLD || d.isEmergencyMode()) {
            System.out.println("Department has too many staff or in emergency mode");
        }

        if (d.getRiskFactor() < AppConfig.HIGH_RISK && d.getSuccessRate() > AppConfig.HIGH_RISK_RATE) {
            System.out.println("Low risk and high success rate");
        }

        if (d.isNightShiftAvailable() && d.getVehicleAssigned() > AppConfig.MIN_VEHICLES_FOR_NIGHT_SHIFT) {
            System.out.println("Night shift is available and there are enough vehicles");
        }

        if (d.isActive()) {
            if (d.getBudget() > AppConfig.TOP_BUDGET_THRESHOLD) {
                System.out.println("Top level active department.");
            }
        }

        if (d.getSecurityLevel() == 'A') {
            if (d.getPriorityLevel() > AppConfig.HIGH_PRIORITY_LEVEL) {
                System.out.println("High security and priority.");
            }
        }

        if (d.getStaffCount() > AppConfig.MIN_STAFF_FOR_TRAINING) {
            if (d.getTrainingHours() > AppConfig.MIN_TRAINING_HOURS) {
                System.out.println("Well trained staff.");
            }
        }

        if (d.getFuelConsumption() > AppConfig.HIGH_FUEL_CONSUMPTION) {
            if (d.getVehicleAssigned() > AppConfig.MIN_VEHICLES_HEAVY_USAGE) {
                System.out.println("Heavy transport usage.");
            }
        }

        String performance =
                (d.getMissionsCompleted() > AppConfig.MIN_MISSIONS_EXPERIENCED)
                        ? (d.getSuccessRate() > AppConfig.HIGH_RISK_RATE
                        ? "Elite department performance."
                        : "Good missions count but average success.")
                        : "Low mission experience.";

        System.out.println(performance);

    }


    public void processTransports() {

        System.out.println("Processing transports...");

        for (Transport t : repository.findAll()) {
            System.out.println("For Each: " + t.getName() + "");
        }

        for (int i = 0; i < repository.findAll().size(); i++) {
            System.out.println("For: " + repository.findAll().get(i).getName() + "");
        }

        int index = 0;
        while (index < repository.findAll().size()) {
            System.out.println("While: " + repository.findAll().get(index).getName() + "");
            index++;
        }

        int j = 0;
        do {
            System.out.println("Do While: " + repository.findAll().get(j).getName() + "");
            j++;
        } while (j < repository.findAll().size());

        for (Transport t : repository.findAll()) {
            for (int k = 1; k <= 2; k++) {
                System.out.println("Nested For: " + t.getName() + " check #" + k);
            }
        }
    }

    public int calculateTotalSpeed(int index, int total) {
        if (index >= repository.findAll().size()) {
            return total;
        }
        Transport current = repository.findAll().get(index);
        total += current.getSpeed();

        return calculateTotalSpeed(index + 1, total);
    }

    public void runDepartmentAnalysis() {
        SecurityDepartment department = config.loadDepartment();
        analyzeDepartment(department);
    }

    public void printAllTransports() {
        if (repository.findAll().isEmpty()) {
            System.out.println("No transports available.");
            return;
        }
        System.out.println("\nAll transports:");
        for (Transport t : repository.findAll()) {
            System.out.println(t);
        }
    }
}
