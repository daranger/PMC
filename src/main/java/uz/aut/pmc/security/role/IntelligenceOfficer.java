package uz.aut.pmc.security.role;

import uz.aut.pmc.security.ability.Intelligence;

public class IntelligenceOfficer extends Role implements Intelligence {
    @Override
    public void gatherIntelligence() {}
    @Override
    public void analyzeData() {}
    @Override
    public void decryptMessage() {}
    @Override
    public void interceptCommunications() {}
    @Override
    public void generateIntelReport() {}
    @Override
    public void monitorTargets() {

    }
    public String getRoleName() {
        return "Intelligence Officer";
    }
}
