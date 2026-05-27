package web;

import javax.servlet.http.HttpServletRequest;

public final class RequestHelper {
    private RequestHelper() {
    }

    public static long requireLong(HttpServletRequest request, String parameterName) {
        String value = request.getParameter(parameterName);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Parameter '" + parameterName + "' is required");
        }

        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Parameter '" + parameterName + "' must be a number");
        }
    }
}
