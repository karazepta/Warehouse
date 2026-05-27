package web;

import service.WarehouseManagementService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class WarehouseStockServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        WarehouseManagementService service = ViewHelper.getWarehouseService(getServletContext());
        request.setAttribute("warehouses", service.getWarehouses());

        String warehouseIdValue = request.getParameter("warehouseId");
        if (warehouseIdValue != null && !warehouseIdValue.isBlank()) {
            try {
                long warehouseId = RequestHelper.requireLong(request, "warehouseId");
                request.setAttribute("selectedWarehouseId", warehouseId);
                request.setAttribute("stock", service.getWarehouseStock(warehouseId));
            } catch (RuntimeException exception) {
                request.setAttribute("error", exception.getMessage());
            }
        }

        ViewHelper.forward(request, response, "/WEB-INF/views/warehouse-stock.jsp");
    }
}
