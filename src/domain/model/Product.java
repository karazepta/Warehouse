package domain.model;

import domain.enums.ProductCategory;

public class Product {
    private final Long id;
    private String name;
    private Double price;
    private ProductCategory category;
    private Long supplierId;


    public Product(Long id, String name, Double price, ProductCategory category, Long supplierId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.supplierId = supplierId;
    }


    public Long getId() {
        return id;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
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
}
