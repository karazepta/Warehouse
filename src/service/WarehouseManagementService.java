package service;

import domain.enums.ProductCategory;
import domain.model.Customer;
import domain.model.Product;
import domain.model.Supplier;
import domain.model.Warehouse;
import domain.repository.CustomerRepository;
import domain.repository.ProductRepository;
import domain.repository.SupplierRepository;
import domain.repository.WarehouseRepository;
import service.dto.ProductStockInfo;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class WarehouseManagementService {
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final CustomerRepository customerRepository;
    private final SupplierRepository supplierRepository;


    public WarehouseManagementService(
            ProductRepository productRepository,
            WarehouseRepository warehouseRepository,
            CustomerRepository customerRepository,
            SupplierRepository supplierRepository
    ) {
        this.productRepository = productRepository;
        this.warehouseRepository = warehouseRepository;
        this.customerRepository = customerRepository;
        this.supplierRepository = supplierRepository;
    }

    public void addProductToWarehouse(Long warehouseId, Long productId, long quantity) {
        validateQuantity(quantity);

        Warehouse warehouse = requireWarehouse(warehouseId);
        Product product = requireProduct(productId);
        requireSupplier(product.getSupplierId());

        warehouse.addProductQuantity(productId, quantity);
        warehouseRepository.update(warehouse);
    }

    public void sellProduct(Long warehouseId, Long productId, Long customerId, long quantity) {
        validateQuantity(quantity);

        Warehouse warehouse = requireWarehouse(warehouseId);
        requireProduct(productId);
        requireCustomer(customerId);

        warehouse.removeProductQuantity(productId, quantity);
        warehouseRepository.update(warehouse);
    }

    public List<ProductStockInfo> getAvailableProducts() {
        Map<Long, Long> totalStock = new LinkedHashMap<>();
        for (Warehouse warehouse : warehouseRepository.getAll()) {
            for (Map.Entry<Long, Long> entry : warehouse.getStockView().entrySet()) {
                totalStock.put(entry.getKey(), totalStock.getOrDefault(entry.getKey(), 0L) + entry.getValue());
            }
        }

        ArrayList<ProductStockInfo> result = new ArrayList<>();
        for (Map.Entry<Long, Long> entry : totalStock.entrySet()) {
            if (entry.getValue() <= 0L) {
                continue;
            }
            Product product = productRepository.getById(entry.getKey());
            if (product != null) {
                result.add(toStockInfo(product, entry.getValue()));
            }
        }
        return result;
    }

    public List<ProductStockInfo> getWarehouseStock(Long warehouseId) {
        Warehouse warehouse = requireWarehouse(warehouseId);
        ArrayList<ProductStockInfo> result = new ArrayList<>();
        for (Map.Entry<Long, Long> entry : warehouse.getStockView().entrySet()) {
            Product product = productRepository.getById(entry.getKey());
            if (product != null) {
                result.add(toStockInfo(product, entry.getValue()));
            }
        }
        return result;
    }

    public Map<ProductCategory, List<Product>> getProductsGroupedByCategory() {
        LinkedHashMap<ProductCategory, List<Product>> result = new LinkedHashMap<>();
        for (ProductCategory category : ProductCategory.values()) {
            List<Product> products = productRepository.getByCategory(category);
            if (!products.isEmpty()) {
                result.put(category, products);
            }
        }
        return result;
    }

    public List<Supplier> getSuppliers() {
        return supplierRepository.getAll();
    }

    public List<Customer> getCustomers() {
        return customerRepository.getAll();
    }

    public List<Warehouse> getWarehouses() {
        return warehouseRepository.getAll();
    }

    public List<Product> getProducts() {
        return productRepository.getAll();
    }

    private ProductStockInfo toStockInfo(Product product, long quantity) {
        return new ProductStockInfo(
                product.getId(),
                product.getName(),
                product.getCategory().name(),
                product.getPrice(),
                product.getSupplierId(),
                quantity
        );
    }

    private Product requireProduct(Long productId) {
        Product product = productRepository.getById(productId);
        if (product == null) {
            throw new IllegalArgumentException("Product with id " + productId + " not found");
        }
        return product;
    }

    private Warehouse requireWarehouse(Long warehouseId) {
        Warehouse warehouse = warehouseRepository.getById(warehouseId);
        if (warehouse == null) {
            throw new IllegalArgumentException("Warehouse with id " + warehouseId + " not found");
        }
        return warehouse;
    }

    private Customer requireCustomer(Long customerId) {
        Customer customer = customerRepository.getById(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer with id " + customerId + " not found");
        }
        return customer;
    }

    private Supplier requireSupplier(Long supplierId) {
        Supplier supplier = supplierRepository.getById(supplierId);
        if (supplier == null) {
            throw new IllegalArgumentException("Supplier with id " + supplierId + " not found");
        }
        return supplier;
    }

    private void validateQuantity(long quantity) {
        if (quantity <= 0L) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }
}
