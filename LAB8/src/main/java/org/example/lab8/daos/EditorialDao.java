
package org.example.demo.daos;

import org.example.demo.beans.Genero;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EditorialDao extends DaoBase {

    @Override protected boolean create(Object entity) throws SQLException { return false; }
    @Override protected boolean delete(int id) throws SQLException { return false; }

    public List<Genero> listarTodos() {
        List<Genero> generos = new ArrayList<>();
        String sql = "SELECT id, nombre FROM genero ORDER BY nombre";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                generos.add(new Genero(rs.getInt("id"), rs.getString("nombre")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return generos;
    }
}
