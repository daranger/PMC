package uz.aut.pmc.security;

public class OperatorRole extends Role {
    @Override
    public boolean canViewStatistics() {
        return true;
    }
    @Override
    public boolean canCreateMission() {
        return false;
    }
    @Override
    public boolean canDeleteMission() {
        return false;
    }
}
