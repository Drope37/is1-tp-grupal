package psa.finanzas.service;

import org.springframework.stereotype.Service;
import psa.finanzas.infrastructure.repository.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
@Service
public class UpdateCostoService {
    private DBConnection dbConnection;
    private static final String QUERY = "UPDATE costo_roles " + "SET costo = ?::money "+ "WHERE id_costo = ? ";
    public UpdateCostoService(DBConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    public void actualizarCosto(String id, String costo) throws SQLException {
        try{
            Connection conn = dbConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(QUERY);
            ps.setString(1, costo);
            ps.setString(2, id);
            ps.executeUpdate();
            conn.close();
        }catch(SQLException e){
            throw  new SQLException(e);
        }
    }

}
