<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Catálogo de Libros</title>
</head>
<body>
<h1>Catálogo de Libros</h1>

<c:if test="${not empty error}">
    <p style="color:red;">Error: ${error}</p>
</c:if>

<form action="LibroController" method="GET">
    <select name="generoFiltro" onchange="this.form.submit()">
        <option value="">-- Filtrar por Género --</option>
        <c:forEach var="gen" items="${generos}">
            <option value="${gen.id}" ${param.generoFiltro == gen.id ? 'selected' : ''}>${gen.nombre}</option>
        </c:forEach>
    </select>

    <select name="editorialFiltro" onchange="this.form.submit()">
        <option value="">-- Filtrar por Editorial --</option>
        <c:forEach var="edit" items="${editoriales}">
            <option value="${edit.id}" ${param.editorialFiltro == edit.id ? 'selected' : ''}>${edit.nombre}</option>
        </c:forEach>
    </select>

    <a href="LibroController">Limpiar Filtros</a>
    <button type="button" onclick="window.location.href='crear_libro.jsp'">+ Agregar Libro</button>
</form>

<table>
    <thead>
    <tr>
        <th>ID</th><th>Título</th><th>Autor</th><th>Páginas</th><th>Premios</th>
        <th>Género</th><th>Editorial</th><th>Acciones</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="libro" items="${libros}">
        <tr>
            <td>${libro.id}</td>
            <td>${libro.titulo}</td>
            <td>${libro.autor}</td>
            <td>${libro.paginas}</td>
            <td>${libro.premios}</td>
            <td>${libro.genero.nombre}</td>      <td>${libro.editorial.nombre}</td>    <td>
            <form action="LibroController" method="POST" style="display:inline;">
                <input type="hidden" name="action" value="borrar">
                <input type="hidden" name="id" value="${libro.id}">

                <c:choose>
                    <c:when test="${libro.premios == 0}">
                        <button type="submit" onclick="return confirm('¿Borrar ${libro.titulo}?')" title="Borrar libro">Borrar</button>
                    </c:when>
                    <c:otherwise>
                        <button type="button" disabled title="No se puede borrar: tiene premios">Borrar</button>
                    </c:otherwise>
                </c:choose>
            </form>
        </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>