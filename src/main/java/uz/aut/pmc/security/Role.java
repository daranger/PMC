package uz.aut.pmc.security;

public abstract class Role {
    public abstract boolean canCreateMission();

    public abstract boolean canDeleteMission();

    public abstract boolean canViewStatistics();
}
