package domain.model;

import java.util.List;

public class Supplier {
    private final Long id;
    private String name;
    private String mail;
    private List<Product> suppliedProducts;


    public Supplier(Long id, String name, String mail, List<Product> suppliedProducts) {
        this.id = id;
        this.name = name;
        this.mail = mail;
        this.suppliedProducts = suppliedProducts;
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

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public List<Product> getSuppliedProducts() {
        return suppliedProducts;
    }

    public void setSuppliedProducts(List<Product> suppliedProducts) {
        this.suppliedProducts = suppliedProducts;
    }
}
