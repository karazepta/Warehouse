package web;

import service.WarehouseManagementService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public final class ViewHelper {
    private ViewHelper() {
    }

    public static WarehouseManagementService getWarehouseService(ServletContext servletContext) {
        Object service = servletContext.getAttribute(ApplicationContextKeys.WAREHOUSE_SERVICE);
        if (!(service instanceof WarehouseManagementService)) {
            throw new IllegalStateException("Warehouse service is not initialized");
        }
        return (WarehouseManagementService) service;
    }

    public static void forward(HttpServletRequest request, HttpServletResponse response, String viewPath)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher(viewPath);
        dispatcher.forward(request, response);
    }
}
