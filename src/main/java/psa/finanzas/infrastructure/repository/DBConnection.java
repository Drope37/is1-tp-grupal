package psa.finanzas.infrastructure.repository;
import java.sql.*;
public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/psa";
    private static final String USUARIO = "admin";
    private static final String CONTRASENA = "admin";
    private static final String CON_CERRADA = "Conexión cerrada.";
    private static final String ERR_CON_CERRADA = "Error al cerrar la conexión: ";

    public DBConnection() {}

    /**
     * Método para obtener una nueva conexión a la base de datos.
     * @return Una nueva conexión SQL.
     * @throws SQLException Si la conexión falla.
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

    /**
     * Método de utilidad para cerrar conexiones de forma segura.
     */
    public void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println(CON_CERRADA);
            } catch (SQLException e) {
                System.err.println(ERR_CON_CERRADA + e.getMessage());
            }
        }
    }
}

