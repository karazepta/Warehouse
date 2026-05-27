package ui;

import domain.model.Customer;
import domain.model.Product;
import domain.model.Supplier;
import domain.model.Warehouse;
import domain.enums.ProductCategory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public enum StartConfig {
    CONFIG;
    private final ArrayList<Product> startProducts;
    private final ArrayList<Warehouse> startWarehouses;
    private final ArrayList<Customer> startCustomers;
    private final ArrayList<Supplier> startSuppliers;


    StartConfig() {
        startProducts = createStartProducts();
        startWarehouses = createStartWarehouses();
        startCustomers = createStartCustomers();
        startSuppliers = createStartSuppliers();
    }

    private ArrayList<Product> createStartProducts() {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product(1L, 1L, "Laptop", 85000.0, ProductCategory.ELECTRONICS));
        products.add(new Product(2L, 1L, "Monitor", 23000.0, ProductCategory.ELECTRONICS));
        products.add(new Product(3L, 2L, "Chocolate", 150.0, ProductCategory.FOOD));
        products.add(new Product(4L, 3L, "Jacket", 6200.0, ProductCategory.CLOTHING));
        products.add(new Product(5L, 4L, "Desk", 14500.0, ProductCategory.FURNITURE));
        products.add(new Product(6L, 2L, "Book Set", 2100.0, ProductCategory.BOOKS));

        return products;
    }

    private ArrayList<Warehouse> createStartWarehouses() {
        ArrayList<Warehouse> warehouses = new ArrayList<>();
        HashMap<Long, Long> centralStock = new HashMap<>();
        centralStock.put(1L, 5L);
        centralStock.put(2L, 8L);
        centralStock.put(3L, 50L);
        centralStock.put(5L, 4L);

        HashMap<Long, Long> reserveStock = new HashMap<>();
        reserveStock.put(3L, 70L);
        reserveStock.put(4L, 12L);
        reserveStock.put(6L, 15L);

        warehouses.add(new Warehouse(1L, "Central Warehouse", "Lenina 10", centralStock));
        warehouses.add(new Warehouse(2L, "Reserve Warehouse", "Sovetskaya 25", reserveStock));

        return warehouses;
    }

    private ArrayList<Supplier> createStartSuppliers() {
        ArrayList<Supplier> suppliers = new ArrayList<>();
        suppliers.add(new Supplier(1L, "Tech Supply", "tech@supply.local", Arrays.asList(1L, 2L)));
        suppliers.add(new Supplier(2L, "Food Trade", "food@trade.local", Arrays.asList(3L, 6L)));
        suppliers.add(new Supplier(3L, "Fashion House", "fashion@house.local", Arrays.asList(4L)));
        suppliers.add(new Supplier(4L, "Office Room", "office@room.local", Arrays.asList(5L)));

        return suppliers;
    }

    private ArrayList<Customer> createStartCustomers() {
        ArrayList<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1L, "Ivan", "Petrov"));
        customers.add(new Customer(2L, "Anna", "Smirnova"));
        customers.add(new Customer(3L, "Oleg", "Volkov"));

        return customers;
    }

    public ArrayList<Product> getStartProducts() {
        return startProducts;
    }

    public ArrayList<Warehouse> getStartWarehouses() {
        return startWarehouses;
    }

    public ArrayList<Customer> getStartCustomers() {
        return startCustomers;
    }

    public ArrayList<Supplier> getStartSuppliers() {
        return startSuppliers;
    }
}
