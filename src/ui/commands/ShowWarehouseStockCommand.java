package ui.commands;

import service.WarehouseManagementService;
import service.dto.ProductStockInfo;
import ui.ConsoleHelper;

import java.util.List;
import java.util.Scanner;

public class ShowWarehouseStockCommand implements Command {
    private final Scanner scanner;
    private final WarehouseManagementService service;


    public ShowWarehouseStockCommand(Scanner scanner, WarehouseManagementService service) {
        this.scanner = scanner;
        this.service = service;
    }

    @Override
    public String getTitle() {
        return "Show stock of warehouse";
    }

    @Override
    public void execute() {
        long warehouseId = ConsoleHelper.readLong(scanner, "Warehouse id: ");
        List<ProductStockInfo> products = service.getWarehouseStock(warehouseId);
        if (products.isEmpty()) {
            System.out.println("Warehouse is empty");
            return;
        }

        for (ProductStockInfo product : products) {
            System.out.println(
                    "Product id=" + product.getProductId() +
                            ", name=" + product.getProductName() +
                            ", quantity=" + product.getQuantity()
            );
        }
    }
}
