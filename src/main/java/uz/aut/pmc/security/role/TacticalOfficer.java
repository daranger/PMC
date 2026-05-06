package uz.aut.pmc.security.role;

import uz.aut.pmc.security.ability.Combat;

public class TacticalOfficer extends Role implements Combat {
    @Override
    public void executeMission() {
    }
    @Override
    public void engageTarget() {
    }
    @Override
    public void conductRaid() {
    }
    @Override
    public void secureArea() {
    }
    @Override
    public void deployUnit() {
    }
    @Override
    public void retreatStrategy() {
    }
    public String getRoleName() {
        return "Tactical Officer";
    }
}
