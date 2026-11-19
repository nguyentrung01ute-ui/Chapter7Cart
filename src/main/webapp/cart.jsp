<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/includes/header.html" %>

<div class="cart-page">
    <h1>Your cart</h1>

    <c:choose>
        <c:when test="${empty sessionScope.cart.items}">
            <p>Your cart is empty.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>Quantity</th>
                    <th>Description</th>
                    <th class="text-right">Price</th>
                    <th class="text-right">Amount</th>
                    <th>&nbsp;</th>
                </tr>
                <c:forEach var="item" items="${sessionScope.cart.items}">
                    <tr>
                        <td>
                            <form class="qty-form" action="cart" method="post">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="productCode" value="${item.product.code}">
                                <input type="text" name="quantity" value="${item.quantity}">
                                <input type="submit" value="Update">
                            </form>
                        </td>
                        <td><c:out value="${item.product.description}"/></td>
                        <td class="text-right">${item.product.priceCurrencyFormat}</td>
                        <td class="text-right">${item.totalCurrencyFormat}</td>
                        <td>
                            <form action="cart" method="post">
                                <input type="hidden" name="action" value="remove">
                                <input type="hidden" name="productCode" value="${item.product.code}">
                                <input type="submit" value="Remove Item" class="btn-danger">
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>

            <div class="cart-total">
                Total: ${sessionScope.cart.totalCurrencyFormat}
            </div>

            <p><b>To change the quantity</b>, enter the new quantity and click on the Update button.</p>
        </c:otherwise>
    </c:choose>

    <div class="cart-actions">
        <form action="cart" method="post">
            <input type="hidden" name="action" value="shop">
            <input type="submit" value="Continue Shopping">
        </form>

        <c:if test="${not empty sessionScope.cart.items}">
            <form action="cart" method="post">
                <input type="hidden" name="action" value="checkout">
                <input type="submit" value="Checkout">
            </form>
        </c:if>
    </div>
</div>

<%@ include file="/includes/footer.jsp" %>