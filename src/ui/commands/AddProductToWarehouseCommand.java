package ui.commands;

import service.WarehouseManagementService;
import ui.ConsoleHelper;

import java.util.Scanner;

public class AddProductToWarehouseCommand implements Command {
    private final Scanner scanner;
    private final WarehouseManagementService service;


    public AddProductToWarehouseCommand(Scanner scanner, WarehouseManagementService service) {
        this.scanner = scanner;
        this.service = service;
    }

    @Override
    public String getTitle() {
        return "Add product units to warehouse";
    }

    @Override
    public void execute() {
        long warehouseId = ConsoleHelper.readLong(scanner, "Warehouse id: ");
        long productId = ConsoleHelper.readLong(scanner, "Product id: ");
        long quantity = ConsoleHelper.readLong(scanner, "Quantity: ");
        service.addProductToWarehouse(warehouseId, productId, quantity);
        System.out.println("Products added to warehouse");
    }
}
