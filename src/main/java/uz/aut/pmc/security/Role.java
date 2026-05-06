package uz.aut.pmc.security;

public abstract class Role {
    public abstract boolean canCreateMission();
    public abstract String getRoleName();
}