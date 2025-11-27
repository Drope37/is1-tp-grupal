package psa.finanzas.infrastructure.repository;

import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;

@Component
public class DBConnection {

    private static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS costo_roles (" +
            "id_costo VARCHAR(255) PRIMARY KEY," +
            "fecha_inicio DATE NOT NULL," +
            "fecha_fin DATE NOT NULL," +
            "costo MONEY NOT NULL," +
            "id_rol VARCHAR(255) NOT NULL" +
            ");";

    private static final String DROP_TABLE = "DROP TABLE IF EXISTS costo_roles";

    private final DataSource dataSource;

    public DBConnection(DataSource dataSource) {
        this.dataSource = dataSource;
    }


    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    private void execQuery(String sql) throws SQLException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);

        } catch (SQLException e) {
            System.err.println("Error ejecutando SQL: " + e.getMessage());
            throw e;
        }
    }

    public void createTables() throws SQLException {
        execQuery(CREATE_TABLE);
    }

    public void deleteTables() throws SQLException {
        execQuery(DROP_TABLE);
    }
}
