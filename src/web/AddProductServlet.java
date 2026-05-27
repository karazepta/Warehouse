package web;

import service.WarehouseManagementService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AddProductServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        prepareForm(request);
        ViewHelper.forward(request, response, "/WEB-INF/views/add-product.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        WarehouseManagementService service = ViewHelper.getWarehouseService(getServletContext());
        prepareForm(request);

        try {
            long warehouseId = RequestHelper.requireLong(request, "warehouseId");
            long productId = RequestHelper.requireLong(request, "productId");
            long quantity = RequestHelper.requireLong(request, "quantity");

            service.addProductToWarehouse(warehouseId, productId, quantity);
            response.sendRedirect(request.getContextPath() + "/add-product?success=1");
        } catch (RuntimeException exception) {
            request.setAttribute("error", exception.getMessage());
            ViewHelper.forward(request, response, "/WEB-INF/views/add-product.jsp");
        }
    }

    private void prepareForm(HttpServletRequest request) {
        WarehouseManagementService service = ViewHelper.getWarehouseService(getServletContext());
        request.setAttribute("warehouses", service.getWarehouses());
        request.setAttribute("products", service.getProducts());
    }
}
