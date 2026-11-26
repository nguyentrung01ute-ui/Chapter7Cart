<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/includes/header.html" %>

<h1>Download registration</h1>

<p>To register for our downloads, enter your name and email
   address below. Then, click on the Submit button.</p>

<c:if test="${not empty message}">
    <p class="error-msg"><i><c:out value='${message}'/></i></p>
</c:if>

<form action="download" method="post">
    <input type="hidden" name="action" value="registerUser">

    <label class="pad_top">Email:</label>
    <input type="email" name="email" value="<c:out value='${user.email}'/>"><br>

    <label class="pad_top">First Name:</label>
    <input type="text" name="firstName" value="<c:out value='${user.firstName}'/>"><br>

    <label class="pad_top">Last Name:</label>
    <input type="text" name="lastName" value="<c:out value='${user.lastName}'/>"><br>

    <label>&nbsp;</label>
    <input type="submit" value="Register" class="margin_left">
</form>

<%@ include file="/includes/footer.jsp" %>
