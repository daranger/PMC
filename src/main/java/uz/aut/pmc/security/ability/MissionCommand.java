package uz.aut.pmc.security.ability;

public interface MissionCommand {
    abstract boolean canCreateMission();
    abstract void planMission();
    abstract void approveOperation();
    abstract void assignTask(String task);
    abstract void issueOrders();
    abstract void reviewMissionReport();
    abstract void coordinateUnits();












}
