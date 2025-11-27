package psa.finanzas.service;

import org.springframework.stereotype.Service;
import psa.finanzas.infrastructure.repository.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
@Service
public class DeleteCostoService {
    private DBConnection dbConnection;
    private static final String QUERY = "DELETE FROM costo_roles  "+ "WHERE id_costo = ?";

    public DeleteCostoService(DBConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    public void borrar_costo(String id) throws SQLException {
        try{
            Connection conn = dbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(QUERY);
            ps.setString(1, id);
            ps.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            throw new SQLException(e);
        }
    }
}
