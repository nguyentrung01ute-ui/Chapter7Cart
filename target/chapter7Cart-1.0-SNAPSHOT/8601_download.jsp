<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/includes/header.html" %>

<h1>Downloads</h1>

<h2><c:out value="${product.description}" default="86 (the band) - True Life Songs and Pictures"/></h2>

<table>
    <tr>
        <th>Song title</th>
        <th>Audio Format</th>
    </tr>
    <tr>
        <td>You Are a Star</td>
        <td><a href="sound/<c:out value='${product.code}' default='8601'/>/star.mp3">MP3</a></td>
    </tr>
    <tr>
        <td>Don't Make No Difference</td>
        <td><a href="sound/<c:out value='${product.code}' default='8601'/>/no_difference.mp3">MP3</a></td>
    </tr>
</table>

<p><a href="download?action=viewAlbums">View list of albums</a></p>
<p><a href="download?action=viewCookies">View all cookies</a></p>

<%@ include file="/includes/footer.jsp" %>
