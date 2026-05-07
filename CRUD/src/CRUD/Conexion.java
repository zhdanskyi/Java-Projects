package CRUD;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private static final String URL = "jdbc:sqlite:database.db";

    public static Connection conectar() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
            System.out.println("Conectado a SQLite");
        } catch (Exception e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }
        return conn;
    }
}

