
package org.example.demo.daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class DaoBase {

    private static final String URL = "jdbc:mysql://localhost:3306/libreria?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    protected Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC Driver not found.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /
    protected abstract boolean create(Object entity) throws SQLException;
    protected abstract boolean delete(int id) throws SQLException;
}
