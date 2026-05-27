package jdbc;

import domain.model.Customer;
import domain.repository.CustomerRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class JdbcCustomerRepository implements CustomerRepository {
    private final ConnectionFactory connectionFactory;


    public JdbcCustomerRepository(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
    }

    @Override
    public void add(Customer item) {
        String sql = "insert into customers(id, name, surname) values (?, ?, ?)";
        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, item.getId());
            statement.setString(2, item.getName());
            statement.setString(3, item.getSurname());
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to add customer", exception);
        }
    }

    @Override
    public void deleteById(Long id) {
        String sql = "delete from customers where id = ?";
        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, id);
            statement.executeUpdate();
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to delete customer", exception);
        }
    }

    @Override
    public ArrayList<Customer> getAll() {
        String sql = "select id, name, surname from customers order by id";
        ArrayList<Customer> customers = new ArrayList<>();
        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()
        ) {
            while (resultSet.next()) {
                customers.add(mapCustomer(resultSet));
            }
            return customers;
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to get all customers", exception);
        }
    }

    @Override
    public Customer getById(Long id) {
        String sql = "select id, name, surname from customers where id = ?";
        try (
                Connection connection = connectionFactory.openConnection();
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    return null;
                }
                return mapCustomer(resultSet);
            }
        } catch (SQLException exception) {
            throw new DataAccessException("Failed to get customer by id", exception);
        }
    }

    private Customer mapCustomer(ResultSet resultSet) throws SQLException {
        return new Customer(
                resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getString("surname")
        );
    }
}
