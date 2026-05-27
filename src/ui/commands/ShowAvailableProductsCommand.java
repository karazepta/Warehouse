package ui.commands;

import service.WarehouseManagementService;
import service.dto.ProductStockInfo;

import java.util.List;

public class ShowAvailableProductsCommand implements Command {
    private final WarehouseManagementService service;


    public ShowAvailableProductsCommand(WarehouseManagementService service) {
        this.service = service;
    }

    @Override
    public String getTitle() {
        return "Show available products";
    }

    @Override
    public void execute() {
        List<ProductStockInfo> products = service.getAvailableProducts();
        if (products.isEmpty()) {
            System.out.println("No available products");
            return;
        }

        for (ProductStockInfo product : products) {
            System.out.println(
                    "Product id=" + product.getProductId() +
                            ", name=" + product.getProductName() +
                            ", category=" + product.getCategoryName() +
                            ", price=" + product.getPrice() +
                            ", supplierId=" + product.getSupplierId() +
                            ", quantity=" + product.getQuantity()
            );
        }
    }
}
