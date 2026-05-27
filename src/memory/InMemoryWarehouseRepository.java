package memory;

import domain.model.Warehouse;
import domain.repository.WarehouseRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class InMemoryWarehouseRepository implements WarehouseRepository {
    private final Map<Long, Warehouse> warehouses = new HashMap<>();


    @Override
    public void add(Warehouse item) {
        warehouses.put(item.getId(), item);
    }

    @Override
    public void deleteById(Long id) {
        warehouses.remove(id);
    }

    @Override
    public ArrayList<Warehouse> getAll() {
        return new ArrayList<>(warehouses.values());
    }

    @Override
    public Warehouse getById(Long id) {
        return warehouses.get(id);
    }
}
