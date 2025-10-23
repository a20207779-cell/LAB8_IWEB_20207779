
package org.example.demo.daos;

import org.example.demo.beans.Libro;
import org.example.demo.beans.Genero;
import org.example.demo.beans.Editorial;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDao extends DaoBase {


    public List<Libro> listarLibros(Integer generoId, Integer editorialId) {
        List<Libro> libros = new ArrayList<>();


        StringBuilder sql = new StringBuilder(
                "SELECT l.*, g.id AS genero_id, g.nombre AS genero_nombre, " +
                        "e.id AS editorial_id, e.nombre AS editorial_nombre " +
                        "FROM libro l JOIN genero g ON l.genero_id = g.id " +
                        "JOIN editorial e ON l.editorial_id = e.id "
        );

        List<Object> params = new ArrayList<>();
        boolean hasWhere = false;


        if (generoId != null && generoId > 0) {
            sql.append(hasWhere ? " AND" : " WHERE").append(" l.genero_id = ?");
            params.add(generoId);
            hasWhere = true;
        }


        if (editorialId != null && editorialId > 0) {
            sql.append(hasWhere ? " AND" : " WHERE").append(" l.editorial_id = ?");
            params.add(editorialId);
            hasWhere = true;
        }

        sql.append(" ORDER BY l.titulo");

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setInt(i + 1, (Integer) params.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Genero genero = new Genero(rs.getInt("genero_id"), rs.getString("genero_nombre"));
                    Editorial editorial = new Editorial(rs.getInt("editorial_id"), rs.getString("editorial_nombre"));

                    Libro libro = new Libro();
                    libro.setId(rs.getInt("id"));
                    libro.setTitulo(rs.getString("titulo"));

                    libro.setPremios(rs.getInt("premios"));
                    libro.setGenero(genero);
                    libro.setEditorial(editorial);

                    libros.add(libro);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return libros;
    }


    @Override
    protected boolean create(Object entity) throws SQLException {
        if (!(entity instanceof Libro)) return false;
        Libro libro = (Libro) entity;

        String sql = "INSERT INTO libro (titulo, autor, paginas, premios, genero_id, editorial_id) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, libro.getTitulo());
            stmt.setString(2, libro.getAutor());
            stmt.setInt(3, libro.getPaginas());
            stmt.setInt(4, libro.getPremios());
            // Se obtienen los IDs del objeto Género/Editorial que se creó con los datos del ComboBox.
            stmt.setInt(5, libro.getGenero().getId());
            stmt.setInt(6, libro.getEditorial().getId());

            return stmt.executeUpdate() > 0;
        }
    }


    @Override
    protected boolean delete(int id) throws SQLException {

        if (getLibroPremios(id) > 0) {
            throw new IllegalArgumentException("No se puede borrar el libro con ID " + id + " porque tiene premios.");
        }

        String sql = "DELETE FROM libro WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }


    private int getLibroPremios(int id) throws SQLException {
        String sql = "SELECT premios FROM libro WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? rs.getInt("premios") : -1;
            }
        }
    }
}
