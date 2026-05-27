package ui;

import domain.repository.CustomerRepository;
import domain.repository.ProductRepository;
import domain.repository.SupplierRepository;
import domain.repository.WarehouseRepository;
import jdbc.ConnectionFactory;
import jdbc.DatabaseConfig;
import jdbc.JdbcCustomerRepository;
import jdbc.JdbcProductRepository;
import jdbc.JdbcSupplierRepository;
import jdbc.JdbcWarehouseRepository;
import service.WarehouseManagementService;
import ui.commands.AddProductToWarehouseCommand;
import ui.commands.Command;
import ui.commands.GroupProductsByCategoryCommand;
import ui.commands.SellProductCommand;
import ui.commands.ShowAvailableProductsCommand;
import ui.commands.ShowCustomersCommand;
import ui.commands.ShowSuppliersCommand;
import ui.commands.ShowWarehouseStockCommand;
import ui.commands.ShowWarehousesCommand;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private final Scanner scanner = new Scanner(System.in);
    private final List<Command> commands;


    public App() {
        ConnectionFactory connectionFactory = new ConnectionFactory(DatabaseConfig.fromSystem());
        ProductRepository productRepository = new JdbcProductRepository(connectionFactory);
        WarehouseRepository warehouseRepository = new JdbcWarehouseRepository(connectionFactory);
        CustomerRepository customerRepository = new JdbcCustomerRepository(connectionFactory);
        SupplierRepository supplierRepository = new JdbcSupplierRepository(connectionFactory);

        WarehouseManagementService service = new WarehouseManagementService(
                productRepository,
                warehouseRepository,
                customerRepository,
                supplierRepository
        );

        commands = createCommands(service);
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int selectedItem = ConsoleHelper.readInt(scanner, "Choose menu item: ");
            if (selectedItem == 0) {
                running = false;
                continue;
            }

            if (selectedItem < 0 || selectedItem > commands.size()) {
                System.out.println("Unknown menu item");
                continue;
            }

            Command command = commands.get(selectedItem - 1);
            try {
                command.execute();
            } catch (RuntimeException exception) {
                System.out.println("Operation failed: " + exception.getMessage());
            }

            System.out.println();
        }

        System.out.println("Application stopped");
    }

    private List<Command> createCommands(WarehouseManagementService service) {
        ArrayList<Command> commandList = new ArrayList<>();
        commandList.add(new AddProductToWarehouseCommand(scanner, service));
        commandList.add(new SellProductCommand(scanner, service));
        commandList.add(new ShowAvailableProductsCommand(service));
        commandList.add(new ShowWarehouseStockCommand(scanner, service));
        commandList.add(new GroupProductsByCategoryCommand(service));
        commandList.add(new ShowSuppliersCommand(service));
        commandList.add(new ShowCustomersCommand(service));
        commandList.add(new ShowWarehousesCommand(service));
        return commandList;
    }

    private void printMenu() {
        System.out.println("Warehouse menu:");
        for (int i = 0; i < commands.size(); i++) {
            System.out.println((i + 1) + ". " + commands.get(i).getTitle());
        }
        System.out.println("0. Exit");
    }
}
