package uz.aut.pmc.security.role;

import uz.aut.pmc.security.ability.Communication;

public class Operator extends Role implements Communication {
    @Override
    public void sendMessage(String msg) {}
    @Override
    public void receiveMessage(String msg) {}
    @Override
    public void establishConnection() {}
    @Override
    public void broadcastSignal() {}
    @Override
    public void accessSystem() {}
    @Override
    public void activateDrone() {}
    @Override
    public void runDiagnostics() {}
    public String getRoleName() {
        return "Operator";
    }
    }

