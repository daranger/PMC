package uz.aut.pmc.security.ability;

public interface Communication {
    abstract void sendMessage(String msg);
    abstract void receiveMessage(String msg);
    abstract void establishConnection();
    abstract void broadcastSignal();
    abstract void accessSystem();
    abstract void activateDrone();
    abstract void runDiagnostics();
}
