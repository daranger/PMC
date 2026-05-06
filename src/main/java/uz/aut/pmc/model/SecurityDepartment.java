package uz.aut.pmc.model;

public class SecurityDepartment {
    private int departmentId;
    private String departmentName;
    private double budget;
    private boolean active;
    private char securityLevel;
    private long equipmentCount;
    private float successRate;
    private short staffCount;
    private byte priorityLevel;
    private String headOfDepartment;
    private int missionsCompleted;
    private double fuelConsumption;
    private boolean emergencyMode;
    private String location;
    private long communicationCode;
    private float trainingHours;
    private int vehicleAssigned;
    private String operatingSystem;
    private double riskFactor;
    private boolean nightShiftAvailable;

    public SecurityDepartment() {
        departmentId = 101;
        departmentName = "Security Department";
        budget = 500000.75;
        active = true;
        securityLevel = 'A';
        equipmentCount = 1500L;
        successRate = 89.5f;
        staffCount = 45;
        priorityLevel = 3;
        headOfDepartment = "Captain Price";
        missionsCompleted = 120;
        fuelConsumption = 350.8;
        emergencyMode = false;
        location = "Sector 7";
        communicationCode = 99887766L;
        trainingHours = 250.5f;
        vehicleAssigned = 12;
        operatingSystem = "Linux";
        riskFactor = 0.65;
        nightShiftAvailable = true;
    }

    public boolean isActive() {
        return active;
    }

    public double getBudget() {
        return budget;
    }

    public int getStaffCount() {
        return staffCount;
    }

    public boolean isEmergencyMode() {
        return emergencyMode;
    }

    public double getRiskFactor() {
        return riskFactor;
    }

    public double getSuccessRate() {
        return successRate;
    }

    public boolean isNightShiftAvailable() {
        return nightShiftAvailable;
    }

    public int getVehicleAssigned() {
        return vehicleAssigned;
    }

    public char getSecurityLevel() {
        return securityLevel;
    }

    public byte getPriorityLevel() {
        return priorityLevel;
    }

    public float getTrainingHours() {
        return trainingHours;
    }

    public double getFuelConsumption() {
        return fuelConsumption;
    }


    public int getMissionsCompleted() {
        return missionsCompleted;
    }
}
