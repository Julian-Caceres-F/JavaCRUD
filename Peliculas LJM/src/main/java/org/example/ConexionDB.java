package org.example;
import java.sql.*;
public class ConexionDB {
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection("jdbc:postgresql://localhost:5432/peliculas_db", "postgres", System.getenv("DB_PASSWORD"));
    }
    public static void probarConexion() {
        try (Connection c = conectar()) { System.out.println("Conexion exitosa a PostgreSQL"); }
        catch (SQLException e) { System.out.println("Error de conexion: " + e.getMessage()); }
    }
}
