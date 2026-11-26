<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/includes/header.html" %>

<h1>Downloads</h1>

<h2><c:out value="${product.description}" default="Paddlefoot - The First CD"/></h2>

<table>
    <tr>
        <th>Song title</th>
        <th>Audio Format</th>
    </tr>
    <tr>
        <td>64 Corvair</td>
        <td><a href="sound/<c:out value='${product.code}' default='pf01'/>/corvair.mp3">MP3</a></td>
    </tr>
    <tr>
        <td>Whiskey Before Breakfast</td>
        <td><a href="sound/<c:out value='${product.code}' default='pf01'/>/whiskey.mp3">MP3</a></td>
    </tr>
</table>

<p><a href="download?action=viewAlbums">View list of albums</a></p>
<p><a href="download?action=viewCookies">View all cookies</a></p>

<%@ include file="/includes/footer.jsp" %>
