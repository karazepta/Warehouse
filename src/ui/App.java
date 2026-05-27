package ui;

import domain.model.Customer;
import domain.model.Product;
import domain.model.Supplier;
import domain.model.Warehouse;
import domain.repository.CustomerRepository;
import domain.repository.ProductRepository;
import domain.repository.SupplierRepository;
import domain.repository.WarehouseRepository;
import memory.InMemoryCustomerRepository;
import memory.InMemoryProductRepository;
import memory.InMemorySupplierRepository;
import memory.InMemoryWarehouseRepository;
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


    public App(StartConfig config) {
        ProductRepository productRepository = new InMemoryProductRepository();
        WarehouseRepository warehouseRepository = new InMemoryWarehouseRepository();
        CustomerRepository customerRepository = new InMemoryCustomerRepository();
        SupplierRepository supplierRepository = new InMemorySupplierRepository();

        fillRepositories(config, productRepository, warehouseRepository, customerRepository, supplierRepository);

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

    private void fillRepositories(
            StartConfig config,
            ProductRepository productRepository,
            WarehouseRepository warehouseRepository,
            CustomerRepository customerRepository,
            SupplierRepository supplierRepository
    ) {
        for (Product product : config.getStartProducts()) {
            productRepository.add(product);
        }
        for (Warehouse warehouse : config.getStartWarehouses()) {
            warehouseRepository.add(warehouse);
        }
        for (Customer customer : config.getStartCustomers()) {
            customerRepository.add(customer);
        }
        for (Supplier supplier : config.getStartSuppliers()) {
            supplierRepository.add(supplier);
        }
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
