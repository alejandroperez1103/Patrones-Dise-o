package laboral.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static Connection conn = null;
    private static final String USER = "root";
    private static final String PASS = "usuario";
    private static final String DB_NAME = "nominas";
    private static final String CONN_URL = "jdbc:mariadb://localhost:3306/" + DB_NAME;

    private Conexion() {}

    public static synchronized Connection getConnection() {
        if (conn == null) {
            try {
                Class.forName("org.mariadb.jdbc.Driver");
                conn = DriverManager.getConnection(CONN_URL, USER, PASS);
            } catch (ClassNotFoundException | SQLException e) {
                throw new RuntimeException("Error al conectar a la base de datos: " + e.getMessage(), e);
            }
        }
        return conn;
    }

    public static synchronized void closeConnection() {
        if (conn != null) {
            try {
                conn.close();
                conn = null;
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
