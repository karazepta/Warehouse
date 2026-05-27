<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>
<h1>Warehouse Stock</h1>
<form method="get" action="${pageContext.request.contextPath}/warehouse-stock">
    <label for="warehouseId">Warehouse</label>
    <select id="warehouseId" name="warehouseId">
        <option value="">Select warehouse</option>
        <c:forEach var="warehouse" items="${warehouses}">
            <c:choose>
                <c:when test="${selectedWarehouseId == warehouse.id}">
                    <option value="${warehouse.id}" selected="selected">${warehouse.name} (${warehouse.id})</option>
                </c:when>
                <c:otherwise>
                    <option value="${warehouse.id}">${warehouse.name} (${warehouse.id})</option>
                </c:otherwise>
            </c:choose>
        </c:forEach>
    </select>
    <button type="submit">Show Stock</button>
</form>

<c:if test="${not empty error}">
    <div class="message-error">${error}</div>
</c:if>

<c:if test="${not empty stock}">
    <table>
        <thead>
        <tr>
            <th>Product ID</th>
            <th>Name</th>
            <th>Quantity</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="item" items="${stock}">
            <tr>
                <td>${item.productId}</td>
                <td>${item.productName}</td>
                <td>${item.quantity}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</c:if>
<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
