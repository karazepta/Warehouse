package jdbc;

import domain.model.Warehouse;
import domain.repository.WarehouseRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class JdbcWarehouseRepository implements WarehouseRepository {
    private final ConnectionFactory connectionFactory;


    public JdbcWarehouseRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public void update(Warehouse warehouse) {
        String updateWarehouseSql = "update warehouses set name = ?, address = ? where id = ?";
        String deleteStockSql = "delete from warehouse_stock where warehouse_id = ?";
        String insertStockSql = "insert into warehouse_stock(warehouse_id, product_id, quantity) values (?, ?, ?)";

        try (Connection connection = connectionFactory.openConnection()) {
            connection.setAutoCommit(false);
            try (
                    PreparedStatement updateWarehouseStatement = connection.prepareStatement(updateWarehouseSql);
                    PreparedStatement deleteStockStatement = connection.prepareStatement(deleteStockSql);
                    PreparedStatement insertStockStatement = connection.prepareStatement(insertStockSql)
            ) {
                updateWarehouseStatement.setString(1, warehouse.getName());
                updateWarehouseStatement.setString(2, warehouse.getAddress());
                updateWarehouseStatement.setLong(3, warehouse.getId());
                updateWarehouseStatement.executeUpdate();

                deleteStockStatement.setLong(1, warehouse.getId());
                deleteStockStatement.executeUpdate();

                for (Map.Entry<Long, Long> entry : warehouse.getStockView().entrySet()) {
                    insertStockStatement.setLong(1, warehouse.getId());
                    insertStockStatement.setLong(2, entry.getKey());
                    insertStockStatement.setLong(3, entry.getValue());
                    insertStockStatement.addBatch();
                }
                insertStockStatement.executeBatch();

                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to update warehouse", exception);
        }
    }

    @Override
    public void add(Warehouse item) {
        String warehouseSql = "insert into warehouses(id, name, address) values (?, ?, ?)";
        String stockSql = "insert into warehouse_stock(warehouse_id, product_id, quantity) values (?, ?, ?)";

        try (Connection connection = connectionFactory.openConnection()) {
            connection.setAutoCommit(false);
            try (
                    PreparedStatement warehouseStatement = connection.prepareStatement(warehouseSql);
                    PreparedStatement stockStatement = connection.prepareStatement(stockSql)
            ) {
                warehouseStatement.setLong(1, item.getId());
                warehouseStatement.setString(2, item.getName());
                warehouseStatement.setString(3, item.getAddress());
                warehouseStatement.executeUpdate();

                for (Map.Entry<Long, Long> entry : item.getStockView().entrySet()) {
                    stockStatement.setLong(1, item.getId());
                    stockStatement.setLong(2, entry.getKey());
                    stockStatement.setLong(3, entry.getValue());
                    stockStatement.addBatch();
                }
                stockStatement.executeBatch();
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to add warehouse", exception);
        }
    }

    @Override
    public void deleteById(Long id) {
        String deleteStockSql = "delete from warehouse_stock where warehouse_id = ?";
        String deleteWarehouseSql = "delete from warehouses where id = ?";

        try (Connection connection = connectionFactory.openConnection()) {
            connection.setAutoCommit(false);
            try (
                    PreparedStatement stockStatement = connection.prepareStatement(deleteStockSql);
                    PreparedStatement warehouseStatement = connection.prepareStatement(deleteWarehouseSql)
            ) {
                stockStatement.setLong(1, id);
                stockStatement.executeUpdate();

                warehouseStatement.setLong(1, id);
                warehouseStatement.executeUpdate();

                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to delete warehouse", exception);
        }
    }

    @Override
    public ArrayList<Warehouse> getAll() {
        String sql = "select id, name, address from warehouses order by id";
        ArrayList<Warehouse> warehouses = new ArrayList<>();

        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                warehouses.add(mapWarehouse(connection, resultSet));
            }
            return warehouses;
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to get all warehouses", exception);
        }
    }

    @Override
    public Warehouse getById(Long id) {
        String sql = "select id, name, address from warehouses where id = ?";
        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return null;
                }
                return mapWarehouse(connection, resultSet);
            }
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to get warehouse by id", exception);
        }
    }

    private Warehouse mapWarehouse(Connection connection, ResultSet resultSet) throws SQLException {
        return new Warehouse(
                resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getString("address"),
                getStock(connection, resultSet.getLong("id"))
        );
    }

    private HashMap<Long, Long> getStock(Connection connection, Long warehouseId) throws SQLException {
        String sql = "select product_id, quantity from warehouse_stock where warehouse_id = ? order by product_id";
        HashMap<Long, Long> stock = new HashMap<>();

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, warehouseId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    stock.put(resultSet.getLong("product_id"), resultSet.getLong("quantity"));
                }
            }
        }

        return stock;
    }
}
