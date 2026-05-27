<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/views/fragments/header.jspf" %>
<h1>Products Grouped By Category</h1>
<c:choose>
    <c:when test="${empty groupedProducts}">
        <p>No products found.</p>
    </c:when>
    <c:otherwise>
        <c:forEach var="entry" items="${groupedProducts}">
            <h2>${entry.key}</h2>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Price</th>
                    <th>Supplier ID</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="product" items="${entry.value}">
                    <tr>
                        <td>${product.id}</td>
                        <td>${product.name}</td>
                        <td>${product.price}</td>
                        <td>${product.supplierId}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:forEach>
    </c:otherwise>
</c:choose>
<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
