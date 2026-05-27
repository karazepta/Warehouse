package domain.model;

import java.util.HashMap;
import java.util.Map;

public class Warehouse {
    private final Long id;
    private String name;
    private String address;
    private HashMap<Long, Long> stock;


    public Warehouse(Long id, String name, String address, HashMap<Long, Long> stock) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.stock = stock;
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

    public HashMap<Long, Long> getStock() {
        return stock;
    }

    public void setStock(HashMap<Long, Long> stock) {
        this.stock = stock;
    }

    public long getProductQuantity(Long productId) {
        Long quantity = stock.get(productId);
        return quantity == null ? 0L : quantity;
    }

    public void addProductQuantity(Long productId, long quantity) {
        stock.put(productId, getProductQuantity(productId) + quantity);
    }

    public void removeProductQuantity(Long productId, long quantity) {
        long currentQuantity = getProductQuantity(productId);
        if (currentQuantity < quantity) {
            throw new IllegalStateException("Not enough product in stock");
        }

        long updatedQuantity = currentQuantity - quantity;
        if (updatedQuantity == 0L) {
            stock.remove(productId);
            return;
        }

        stock.put(productId, updatedQuantity);
    }

    public Map<Long, Long> getStockView() {
        return new HashMap<>(stock);
    }
}
