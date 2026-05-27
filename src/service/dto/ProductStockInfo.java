package service.dto;

public class ProductStockInfo {
    private final Long productId;
    private final String productName;
    private final String categoryName;
    private final Double price;
    private final Long supplierId;
    private final long quantity;


    public ProductStockInfo(
            Long productId,
            String productName,
            String categoryName,
            Double price,
            Long supplierId,
            long quantity
    ) {
        this.productId = productId;
        this.productName = productName;
        this.categoryName = categoryName;
        this.price = price;
        this.supplierId = supplierId;
        this.quantity = quantity;
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public Double getPrice() {
        return price;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public long getQuantity() {
        return quantity;
    }
}
