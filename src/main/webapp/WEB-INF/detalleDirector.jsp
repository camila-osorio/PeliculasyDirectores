<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Películas por Director</title>
</head>
<body>
    <h2>Películas por Director</h2>

    <c:choose>
        <c:when test="${not empty peliculas}">
            <p><strong>Director:</strong> ${director}</p>
            <ul>
                <c:forEach var="pelicula" items="${peliculas}">
                    <li>${pelicula}</li>
                </c:forEach>
            </ul>
        </c:when>
        <c:otherwise>
            <p style="color:red;">${mensaje}</p>
        </c:otherwise>
    </c:choose>

    <a href="/peliculas">Volver a la lista completa</a>
</body>
</html>