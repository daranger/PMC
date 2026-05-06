package uz.aut.pmc.security.role;

import uz.aut.pmc.security.ability.MissionCommand;

public class Commander extends Role implements MissionCommand {
    @Override
    public boolean canCreateMission() {
        return true;
    }
    @Override
    public void planMission() {}
    @Override
    public void approveOperation() {}
    @Override
    public void assignTask(String task) {}
    @Override
    public void issueOrders() {}
    @Override
    public void reviewMissionReport() {}
    @Override
    public void coordinateUnits() {}

    @Override
    public String getRoleName() {
        return "COMMANDER";
    }
}