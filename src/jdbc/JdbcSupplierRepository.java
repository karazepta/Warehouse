package jdbc;

import domain.model.Supplier;
import domain.repository.SupplierRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcSupplierRepository implements SupplierRepository {
    private final ConnectionFactory connectionFactory;


    public JdbcSupplierRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public void add(Supplier item) {
        String supplierSql = "insert into suppliers(id, name, mail) values (?, ?, ?)";
        String productSql = "insert into supplier_products(supplier_id, product_id) values (?, ?)";

        try (Connection connection = connectionFactory.openConnection()) {
            connection.setAutoCommit(false);

            try (
                    PreparedStatement supplierStatement = connection.prepareStatement(supplierSql);
                    PreparedStatement productStatement = connection.prepareStatement(productSql)
            ) {
                supplierStatement.setLong(1, item.getId());
                supplierStatement.setString(2, item.getName());
                supplierStatement.setString(3, item.getMail());
                supplierStatement.executeUpdate();

                for (Long productId : item.getSuppliedProducts()) {
                    productStatement.setLong(1, item.getId());
                    productStatement.setLong(2, productId);
                    productStatement.addBatch();
                }
                productStatement.executeBatch();
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to add supplier", exception);
        }
    }

    @Override
    public void deleteById(Long id) {
        String deleteProductsSql = "delete from supplier_products where supplier_id = ?";
        String deleteSupplierSql = "delete from suppliers where id = ?";

        try (Connection connection = connectionFactory.openConnection()) {
            connection.setAutoCommit(false);
            try (
                    PreparedStatement productsStatement = connection.prepareStatement(deleteProductsSql);
                    PreparedStatement supplierStatement = connection.prepareStatement(deleteSupplierSql)
            ) {
                productsStatement.setLong(1, id);
                productsStatement.executeUpdate();

                supplierStatement.setLong(1, id);
                supplierStatement.executeUpdate();

                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to delete supplier", exception);
        }
    }

    @Override
    public ArrayList<Supplier> getAll() {
        String sql = "select id, name, mail from suppliers order by id";
        ArrayList<Supplier> suppliers = new ArrayList<>();

        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                suppliers.add(mapSupplier(connection, resultSet));
            }
            return suppliers;
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to get all suppliers", exception);
        }
    }

    @Override
    public Supplier getById(Long id) {
        String sql = "select id, name, mail from suppliers where id = ?";
        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return null;
                }
                return mapSupplier(connection, resultSet);
            }
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to get supplier by id", exception);
        }
    }

    private Supplier mapSupplier(Connection connection, ResultSet resultSet) throws SQLException {
        return new Supplier(
                resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getString("mail"),
                getSuppliedProducts(connection, resultSet.getLong("id"))
        );
    }

    private List<Long> getSuppliedProducts(Connection connection, Long supplierId) throws SQLException {
        String sql = "select product_id from supplier_products where supplier_id = ? order by product_id";
        ArrayList<Long> suppliedProducts = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, supplierId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    suppliedProducts.add(resultSet.getLong("product_id"));
                }
            }
        }

        return suppliedProducts;
    }
}
