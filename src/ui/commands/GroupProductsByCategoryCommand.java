package ui.commands;

import domain.enums.ProductCategory;
import domain.model.Product;
import service.WarehouseManagementService;

import java.util.List;
import java.util.Map;

public class GroupProductsByCategoryCommand implements Command {
    private final WarehouseManagementService service;


    public GroupProductsByCategoryCommand(WarehouseManagementService service) {
        this.service = service;
    }

    @Override
    public String getTitle() {
        return "Group products by category";
    }

    @Override
    public void execute() {
        Map<ProductCategory, List<Product>> groupedProducts = service.getProductsGroupedByCategory();
        if (groupedProducts.isEmpty()) {
            System.out.println("No products found");
            return;
        }

        for (Map.Entry<ProductCategory, List<Product>> entry : groupedProducts.entrySet()) {
            System.out.println(entry.getKey().name() + ":");
            for (Product product : entry.getValue()) {
                System.out.println(
                        "  id=" + product.getId() +
                                ", name=" + product.getName() +
                                ", price=" + product.getPrice() +
                                ", supplierId=" + product.getSupplierId()
                );
            }
        }
    }
}
