package ui.commands;

import domain.model.Customer;
import service.WarehouseManagementService;

import java.util.List;

public class ShowCustomersCommand implements Command {
    private final WarehouseManagementService service;


    public ShowCustomersCommand(WarehouseManagementService service) {
        this.service = service;
    }

    @Override
    public String getTitle() {
        return "Show customers";
    }

    @Override
    public void execute() {
        List<Customer> customers = service.getCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found");
            return;
        }

        for (Customer customer : customers) {
            System.out.println(
                    "Customer id=" + customer.getId() +
                            ", name=" + customer.getName() +
                            ", surname=" + customer.getSurname()
            );
        }
    }
}
