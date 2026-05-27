package ui.commands;

import domain.model.Supplier;
import service.WarehouseManagementService;

import java.util.List;

public class ShowSuppliersCommand implements Command {
    private final WarehouseManagementService service;


    public ShowSuppliersCommand(WarehouseManagementService service) {
        this.service = service;
    }

    @Override
    public String getTitle() {
        return "Show suppliers";
    }

    @Override
    public void execute() {
        List<Supplier> suppliers = service.getSuppliers();
        if (suppliers.isEmpty()) {
            System.out.println("No suppliers found");
            return;
        }

        for (Supplier supplier : suppliers) {
            System.out.println(
                    "Supplier id=" + supplier.getId() +
                            ", name=" + supplier.getName() +
                            ", mail=" + supplier.getMail() +
                            ", suppliedProducts=" + supplier.getSuppliedProducts()
            );
        }
    }
}
