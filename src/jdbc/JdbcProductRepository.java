package jdbc;

import domain.enums.ProductCategory;
import domain.model.Product;
import domain.repository.ProductRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcProductRepository implements ProductRepository {
    private final ConnectionFactory connectionFactory;


    public JdbcProductRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public List<Product> getByCategory(ProductCategory category) {
        String sql = "select id, supplier_id, name, price, category from products where category = ? order by id";
        ArrayList<Product> products = new ArrayList<>();

        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, category.name());
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    products.add(mapProduct(resultSet));
                }
            }
            return products;
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to get products by category", exception);
        }
    }

    @Override
    public void add(Product item) {
        String sql = "insert into products(id, supplier_id, name, price, category) values (?, ?, ?, ?, ?)";
        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, item.getId());
            statement.setLong(2, item.getSupplierId());
            statement.setString(3, item.getName());
            statement.setDouble(4, item.getPrice());
            statement.setString(5, item.getCategory().name());
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to add product", exception);
        }
    }

    @Override
    public void deleteById(Long id) {
        String sql = "delete from products where id = ?";
        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to delete product", exception);
        }
    }

    @Override
    public ArrayList<Product> getAll() {
        String sql = "select id, supplier_id, name, price, category from products order by id";
        ArrayList<Product> products = new ArrayList<>();

        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                products.add(mapProduct(resultSet));
            }
            return products;
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to get all products", exception);
        }
    }

    @Override
    public Product getById(Long id) {
        String sql = "select id, supplier_id, name, price, category from products where id = ?";
        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return null;
                }
                return mapProduct(resultSet);
            }
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to get product by id", exception);
        }
    }

    private Product mapProduct(ResultSet resultSet) throws SQLException {
        return new Product(
                resultSet.getLong("id"),
                resultSet.getLong("supplier_id"),
                resultSet.getString("name"),
                resultSet.getDouble("price"),
                ProductCategory.valueOf(resultSet.getString("category"))
        );
    }
}
