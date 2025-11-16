package psa.finanzas.service;

import psa.finanzas.infrastructure.repository.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.UUID;

public class CreateCostoService {
    private DBConnection dbConnection;
    private static final String QUERY = "INSERT INTO costo_roles(id_costo, fecha_inicio, fecha_fin, costo, id_rol) VALUES (?, ?, ?, ?::money, ?)";
    public CreateCostoService(DBConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    public void crear_costo(LocalDate desde, LocalDate hasta, String cost, String rol) throws SQLException {
        Connection conn = null;
        try {
            conn = dbConnection.getConnection();
            conn.setAutoCommit(false);

            verificar_fechas(conn, desde, hasta, rol);

            String id = UUID.randomUUID().toString();
            PreparedStatement ps = conn.prepareStatement(QUERY);
            ps.setString(1, id);
            ps.setDate(2, Date.valueOf(desde));
            ps.setDate(3, Date.valueOf(hasta));
            ps.setString(4, cost);
            ps.setString(5, rol);
            ps.executeUpdate();

            conn.commit();

        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) conn.close();
        }
    }


    private boolean verificar_fechas(Connection conn, LocalDate desde, LocalDate hasta, String rol) throws SQLException {
        boolean valido = true;
        String sql = "SELECT 1 FROM costo_roles " +
                "WHERE id_rol = ? " +
                "AND fecha_inicio <= ? " +
                "AND fecha_fin >= ? " +
                "LIMIT 1";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, rol);
        ps.setDate(2, java.sql.Date.valueOf(hasta));
        ps.setDate(3, java.sql.Date.valueOf(desde));

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            valido = false;
        }
        return valido;
    }

}
