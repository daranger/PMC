package uz.aut.pmc.security;

public class CommanderRole extends Role {
    @Override
    public boolean canCreateMission() {
        return true;
    }
    @Override
    public boolean canDeleteMission() {
        return true;
    }
    @Override
    public boolean canViewStatistics() {
        return true;
    }
}