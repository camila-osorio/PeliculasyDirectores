<%-- Directivos --%>
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="ISO-8859-1">
        <title>Películas</title>
    </head>
    <body>
        <h2>Películas y Directores</h2>
        <table border="1">
            <tr>
                <th>Película</th>
                <th>Director</th>
            </tr>
            <c:forEach var="pelicula" items="${peliculas}">
                <tr>
                    <td>${pelicula.key}</td>
                    <td>${pelicula.value}</td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>