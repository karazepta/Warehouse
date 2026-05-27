package memory;

import domain.model.Supplier;
import domain.repository.SupplierRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class InMemorySupplierRepository implements SupplierRepository {
    private final Map<Long, Supplier> suppliers = new HashMap<>();

    @Override
    public void add(Supplier item) {
        suppliers.put(item.getId(), item);
    }

    @Override
    public void deleteById(Long id) {
        suppliers.remove(id);
    }

    @Override
    public ArrayList<Supplier> getAll() {
        return new ArrayList<>(suppliers.values());
    }

    @Override
    public Supplier getById(Long id) {
        return suppliers.get(id);
    }
}
