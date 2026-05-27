package web;

import service.WarehouseManagementService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class SuppliersServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        WarehouseManagementService service = ViewHelper.getWarehouseService(getServletContext());
        request.setAttribute("suppliers", service.getSuppliers());
        ViewHelper.forward(request, response, "/WEB-INF/views/suppliers.jsp");
    }
}
