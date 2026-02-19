package uz.aut.pmc.repository;
import uz.aut.pmc.model.Transport;
import java.util.List;
import java.util.ArrayList;

public class TransportRepository {
    private final List<Transport> storage = new ArrayList<>();

    public void save(Transport transport) {
        storage.add(transport);
    }

    public List<Transport> findAll() {
        return storage;
    }

}