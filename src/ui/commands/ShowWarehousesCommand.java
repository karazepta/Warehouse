package ui.commands;

import domain.model.Warehouse;
import service.WarehouseManagementService;

import java.util.List;

public class ShowWarehousesCommand implements Command {
    private final WarehouseManagementService service;


    public ShowWarehousesCommand(WarehouseManagementService service) {
        this.service = service;
    }

    @Override
    public String getTitle() {
        return "Show warehouses";
    }

    @Override
    public void execute() {
        List<Warehouse> warehouses = service.getWarehouses();
        if (warehouses.isEmpty()) {
            System.out.println("No warehouses found");
            return;
        }

        for (Warehouse warehouse : warehouses) {
            System.out.println(
                    "Warehouse id=" + warehouse.getId() +
                            ", name=" + warehouse.getName() +
                            ", address=" + warehouse.getAddress()
            );
        }
    }
}
