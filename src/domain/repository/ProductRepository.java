package domain.repository;

import domain.enums.ProductCategory;
import domain.model.Product;

import java.util.List;

public interface ProductRepository extends PartialCRUDRepository<Product> {
    List<Product> getByCategory(ProductCategory category);
}
