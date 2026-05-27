package web;

import service.WarehouseManagementService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AvailableProductsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        WarehouseManagementService service = ViewHelper.getWarehouseService(getServletContext());
        request.setAttribute("products", service.getAvailableProducts());
        ViewHelper.forward(request, response, "/WEB-INF/views/available-products.jsp");
    }
}
