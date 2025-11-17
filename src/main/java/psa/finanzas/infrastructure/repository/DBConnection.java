package psa.finanzas.infrastructure.repository;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.time.LocalDate;

@Component
public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/psa";
    private static final String USUARIO = "admin";
    private static final String CONTRASENA = "admin";
    private static final String CON_CERRADA = "Conexión cerrada.";
    private static final String ERR_CON_CERRADA = "Error al cerrar la conexión: ";
    private static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS costo_roles (" +
            "id_costo VARCHAR(255) PRIMARY KEY," +
            "fecha_inicio date NOT NULL," +
            "fecha_fin date NOT NULL," +
            "costo money NOT NULL," +
            "id_rol varchar(255) NOT NULL" +
            ");";
    private static final String DROP_TABLE = "DROP TABLE IF EXISTS costo_roles";
    public DBConnection() {}

    /**
     * Método para obtener una nueva conexión a la base de datos.
     * @return Una nueva conexión SQL.
     * @throws SQLException Si la conexión falla.
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

    private void exec_query(String sql) throws SQLException {
        try {
            Connection conn = getConnection();
            Statement stmt = conn.createStatement();

            stmt.executeUpdate(sql);
            System.out.println("Tabla costo_roles creada (o ya existía)");

        } catch (SQLException e) {
            System.err.println("Error creando tablas: " + e.getMessage());
            throw e;
        }
    }

    public void insert_hardodeado() throws SQLException{
        try {
            Connection conn = getConnection();
            Statement stmt = conn.createStatement();
            String sql = "INSERT INTO costo_roles(id_costo, fecha_inicio, fecha_fin, costo, id_rol) VALUES (?, ?, ?, ?::money, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            LocalDate hoy = LocalDate.now();
            LocalDate dentroDeUnMes = hoy.plusMonths(1);
            ps.setString(1, "costo_1");
            ps.setDate(2, java.sql.Date.valueOf(hoy));
            ps.setDate(3, java.sql.Date.valueOf(dentroDeUnMes));
            ps.setString(4, "1.00");
            ps.setString(5, "rol_1");
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error creando tablas: " + e.getMessage());
            throw e;
        }
    }
    public void create_tables() throws SQLException {
        exec_query(CREATE_TABLE);
    }
    public void delete_tables() throws SQLException {
        exec_query(DROP_TABLE);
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

