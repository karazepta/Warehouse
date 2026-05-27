package memory;

import domain.enums.ProductCategory;
import domain.model.Product;
import domain.repository.ProductRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> products = new HashMap<>();


    private ArrayList<Product> filter(ArrayList<Product> products, Predicate<Product> predicate) {
        ArrayList<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (predicate.test(product)) result.add(product);
        }
        return result;
    }


    @Override
    public ArrayList<Product> getByCategory(ProductCategory category) {
        return filter(new ArrayList<>(products.values()), product -> product.getCategory().equals(category));
    }

    @Override
    public void add(Product item) {
        products.put(item.getId(), item);
    }

    @Override
    public void deleteById(Long id) {
        products.remove(id);
    }

    @Override
    public ArrayList<Product> getAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public Product getById(Long id) {
        return products.get(id);
    }
}
