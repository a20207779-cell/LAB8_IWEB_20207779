<form action="LibroController" method="POST">
    <input type="hidden" name="action" value="crear"> <select name="genero_id" required>
    <c:forEach var="gen" items="${generos}">
        <option value="${gen.id}">${gen.nombre}</option>
    </c:forEach>
</select>

    <select name="editorial_id" required>
        <c:forEach var="edit" items="${editoriales}">
            <option value="${edit.id}">${edit.nombre}</option>
        </c:forEach>
    </select>

    <button type="submit">Guardar Libro</button>
</form>
