package uz.aut.pmc.security;

public class OperatorRole extends Role {
    @Override
    public boolean canCreateMission() {
        return false;
    }
    public String getRoleName() {
        return "OPERATOR";
    }
}
