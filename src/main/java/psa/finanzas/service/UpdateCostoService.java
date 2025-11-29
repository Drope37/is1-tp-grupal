package psa.finanzas.service;

import org.springframework.stereotype.Service;
import psa.finanzas.infrastructure.repository.DBConnection;
import java.sql.*;
import java.time.LocalDate;

@Service
public class UpdateCostoService {
    private DBConnection dbConnection;
    
    // Actualiza costo y fechas donde coincida el ID
    private static final String QUERY = "UPDATE costo_roles SET costo = ?::money, fecha_inicio = ?, fecha_fin = ? WHERE id_costo = ?";

    public UpdateCostoService(DBConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    public void actualizarCosto(String id, Double costo, int mes, int anio) throws SQLException {
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(QUERY)) {
            String costo_bdd = costo.toString();
            ps.setString(1, costo_bdd);
            LocalDate inicio = LocalDate.of(anio, mes, 1);
            LocalDate fin = LocalDate.of(anio, mes, LocalDate.of(anio, mes, 1).lengthOfMonth());
            ps.setDate(2, Date.valueOf(inicio));
            ps.setDate(3, Date.valueOf(fin));
            ps.setString(4, id); // El WHERE id_costo = ?
            
            ps.executeUpdate();
        } catch(SQLException e){
            throw new SQLException("Error actualizando costo", e);
        }
    }
}