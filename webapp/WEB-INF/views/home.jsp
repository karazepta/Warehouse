<%@ include file="/WEB-INF/views/fragments/header.jspf" %>
<h1>Warehouse Management</h1>
<p>Web interface for warehouse operations.</p>
<ul>
    <li><a href="${pageContext.request.contextPath}/products/available">View available products</a></li>
    <li><a href="${pageContext.request.contextPath}/warehouse-stock">View stock by warehouse</a></li>
    <li><a href="${pageContext.request.contextPath}/products/grouped">View grouped products</a></li>
    <li><a href="${pageContext.request.contextPath}/suppliers">View suppliers</a></li>
    <li><a href="${pageContext.request.contextPath}/customers">View customers</a></li>
    <li><a href="${pageContext.request.contextPath}/add-product">Add product units to warehouse</a></li>
    <li><a href="${pageContext.request.contextPath}/sell-product">Sell product to customer</a></li>
</ul>
<%@ include file="/WEB-INF/views/fragments/footer.jspf" %>
