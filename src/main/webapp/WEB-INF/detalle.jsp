<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Detalle de Película</title>
</head>
<body>
    <h2>Detalle de Película</h2>
    <%-- Bloque de condiciones --%>
    <c:choose>
        <%-- si la variable director no está vacía --%>
        <c:when test="${not empty director}">  
            <p><strong>Película:</strong> ${nombrePelicula}</p>
            <p><strong>Director:</strong> ${director}</p>
        </c:when>
        <c:otherwise>
            <p style="color:red;">${mensaje}</p>
        </c:otherwise>
    </c:choose>

    <a href="/peliculas">Volver a la lista</a>
</body>
</html>