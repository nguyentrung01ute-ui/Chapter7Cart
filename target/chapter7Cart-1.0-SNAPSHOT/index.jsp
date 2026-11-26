<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/includes/header.html" %>

<h1>CD list</h1>

<table>
    <tr>
        <th>Description</th>
        <th class="right">Price</th>
        <th>&nbsp;</th>
    </tr>
    <c:forEach var="product" items="${products}">
        <tr>
            <td><c:out value='${product.description}'/></td>
            <td class="right">${product.priceCurrencyFormat}</td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="productCode" value="<c:out value='${product.code}'/>">
                    <input type="submit" value="Add To Cart">
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<div class="cart-actions">
    <a href="<c:url value='/cart?action=view'/>">View Cart
        <c:if test="${not empty sessionScope.cart.items}">
            (<c:out value='${sessionScope.cart.count}'/> items)
        </c:if>
    </a>
</div>

<%@ include file="/includes/footer.jsp" %>
