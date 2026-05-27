package web;

import service.WarehouseManagementService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class SellProductServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        prepareForm(request);
        ViewHelper.forward(request, response, "/WEB-INF/views/sell-product.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        WarehouseManagementService service = ViewHelper.getWarehouseService(getServletContext());
        prepareForm(request);

        try {
            long warehouseId = RequestHelper.requireLong(request, "warehouseId");
            long productId = RequestHelper.requireLong(request, "productId");
            long customerId = RequestHelper.requireLong(request, "customerId");
            long quantity = RequestHelper.requireLong(request, "quantity");

            service.sellProduct(warehouseId, productId, customerId, quantity);
            response.sendRedirect(request.getContextPath() + "/sell-product?success=1");
        } catch (RuntimeException exception) {
            request.setAttribute("error", exception.getMessage());
            ViewHelper.forward(request, response, "/WEB-INF/views/sell-product.jsp");
        }
    }

    private void prepareForm(HttpServletRequest request) {
        WarehouseManagementService service = ViewHelper.getWarehouseService(getServletContext());
        request.setAttribute("warehouses", service.getWarehouses());
        request.setAttribute("products", service.getProducts());
        request.setAttribute("customers", service.getCustomers());
    }
}
