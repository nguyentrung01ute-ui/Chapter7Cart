<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/includes/header.html" %>

<div class="cart-page">
    <h1>Order Confirmed</h1>
    <p>Thank you for your purchase! Here is your order summary:</p>

    <c:if test="${not empty orderCart.items}">
        <table>
            <tr>
                <th>Quantity</th>
                <th>Description</th>
                <th class="text-right">Price</th>
                <th class="text-right">Amount</th>
            </tr>
            <c:forEach var="item" items="${orderCart.items}">
                <tr>
                    <td>${item.quantity}</td>
                    <td><c:out value="${item.product.description}"/></td>
                    <td class="text-right">${item.product.priceCurrencyFormat}</td>
                    <td class="text-right">${item.totalCurrencyFormat}</td>
                </tr>
            </c:forEach>
        </table>

        <div class="cart-total">
            Total Paid: ${orderCart.totalCurrencyFormat}
        </div>
    </c:if>

    <div class="cart-actions">
        <form action="cart" method="post">
            <input type="hidden" name="action" value="shop">
            <input type="submit" value="Continue Shopping">
        </form>
    </div>
</div>

<%@ include file="/includes/footer.jsp" %>