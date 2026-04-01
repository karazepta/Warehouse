package domain.model;

import domain.enums.ProductCategory;

public class Product {
    private final Long id;
    private Long supplierId;
    private String name;
    private Double price;
    private ProductCategory category;


    public Product(Long id, Long supplierId, String name, Double price, ProductCategory category) {
        this.id = id;
        this.category = category;
        this.price = price;
        this.name = name;
        this.supplierId = supplierId;
    }

    public Long getId() {
        return id;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }
}
