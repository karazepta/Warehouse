package domain.model;

import java.util.HashMap;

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
}
