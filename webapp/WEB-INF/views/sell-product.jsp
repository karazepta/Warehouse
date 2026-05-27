<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>
<h1>Sell Product To Customer</h1>
<c:if test="${param.success == '1'}">
    <div class="message-success">Product was sold successfully.</div>
</c:if>
<c:if test="${not empty error}">
    <div class="message-error">${error}</div>
</c:if>

<form method="post" action="${pageContext.request.contextPath}/sell-product">
    <label for="warehouseId">Warehouse</label>
    <select id="warehouseId" name="warehouseId">
        <c:forEach var="warehouse" items="${warehouses}">
            <option value="${warehouse.id}">${warehouse.name} (${warehouse.id})</option>
        </c:forEach>
    </select>

    <label for="productId">Product</label>
    <select id="productId" name="productId">
        <c:forEach var="product" items="${products}">
            <option value="${product.id}">${product.name} (${product.id})</option>
        </c:forEach>
    </select>

    <label for="customerId">Customer</label>
    <select id="customerId" name="customerId">
        <c:forEach var="customer" items="${customers}">
            <option value="${customer.id}">${customer.name} ${customer.surname} (${customer.id})</option>
        </c:forEach>
    </select>

    <label for="quantity">Quantity</label>
    <input id="quantity" name="quantity" type="number" min="1" required>

    <button type="submit">Sell Product</button>
</form>
<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
