package domain.repository;

import domain.model.Warehouse;

public interface WarehouseRepository extends PartialCRUDRepository<Warehouse> {
    void update(Warehouse warehouse);
}
