package memory;

import domain.model.Customer;
import domain.repository.CustomerRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class InMemoryCustomerRepository implements CustomerRepository {
    private final Map<Long, Customer> customers = new HashMap<>();


    @Override
    public void add(Customer item) {
        customers.put(item.getId(), item);
    }

    @Override
    public void deleteById(Long id) {
        customers.remove(id);
    }

    @Override
    public ArrayList<Customer> getAll() {
        return new ArrayList<>(customers.values());
    }

    @Override
    public Customer getById(Long id) {
        return customers.get(id);
    }
}
