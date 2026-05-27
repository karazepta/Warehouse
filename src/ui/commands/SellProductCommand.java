package ui.commands;

import service.WarehouseManagementService;
import ui.ConsoleHelper;

import java.util.Scanner;

public class SellProductCommand implements Command {
    private final Scanner scanner;
    private final WarehouseManagementService service;


    public SellProductCommand(Scanner scanner, WarehouseManagementService service) {
        this.scanner = scanner;
        this.service = service;
    }

    @Override
    public String getTitle() {
        return "Sell product to customer";
    }

    @Override
    public void execute() {
        long warehouseId = ConsoleHelper.readLong(scanner, "Warehouse id: ");
        long productId = ConsoleHelper.readLong(scanner, "Product id: ");
        long customerId = ConsoleHelper.readLong(scanner, "Customer id: ");
        long quantity = ConsoleHelper.readLong(scanner, "Quantity: ");
        service.sellProduct(warehouseId, productId, customerId, quantity);
        System.out.println("Product sold");
    }
}
