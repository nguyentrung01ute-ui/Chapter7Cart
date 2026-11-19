<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/includes/header.html" %>

<div class="cart-page">
    <h1>CD list</h1>
    <p>Choose an album below to add it to your shopping cart.</p>

    <c:choose>
        <c:when test="${empty products}">
            <p>Chưa có dữ liệu sản phẩm. Hãy truy cập qua <a href="cart?action=shop">Cart Servlet</a>.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>Description</th>
                    <th class="text-right">Price</th>
                    <th>&nbsp;</th>
                </tr>
                <c:forEach var="p" items="${products}">
                    <tr>
                        <td><c:out value="${p.description}"/></td>
                        <td class="text-right">${p.priceCurrencyFormat}</td>
                        <td>
                            <form action="cart" method="post">
                                <input type="hidden" name="action" value="add">
                                <input type="hidden" name="productCode" value="${p.code}">
                                <input type="submit" value="Add To Cart">
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

    <div class="cart-actions">
        <a href="cart?action=view">View Cart
            <c:if test="${not empty sessionScope.cart.items}">
                (${sessionScope.cart.count} items)
            </c:if>
        </a>
    </div>
</div>

<%@ include file="/includes/footer.jsp" %>