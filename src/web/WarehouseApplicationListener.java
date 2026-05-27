package web;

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

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public class WarehouseApplicationListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent event) {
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

        ServletContext context = event.getServletContext();
        context.setAttribute(ApplicationContextKeys.WAREHOUSE_SERVICE, service);
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
    }
}
