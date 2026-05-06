package uz.aut.pmc.security;

public class CommanderRole extends Role {
    @Override
    public boolean canCreateMission() {
        return true;
    }
    public String getRoleName() {
        return "COMMANDER";
    }
}