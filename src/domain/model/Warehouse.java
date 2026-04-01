package domain.model;

import java.util.List;

public class Warehouse {
    private final Long id;
    private String name;
    private String address;
    private List<Product> products;
    private List<Supplier> suppliers;


    public Warehouse(Long id, String name, String address, List<Product> products, List<Supplier> suppliers) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.products = products;
        this.suppliers = suppliers;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<Supplier> getSuppliers() {
        return suppliers;
    }

    public void setSuppliers(List<Supplier> suppliers) {
        this.suppliers = suppliers;
    }
}
