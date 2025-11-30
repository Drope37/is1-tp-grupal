package psa.finanzas.infrastructure.repository;

import org.springframework.stereotype.Repository;
import psa.finanzas.domain.CostoRol;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CostoRolRepository {
    private final DBConnection db;

    public CostoRolRepository(DBConnection db) {
        this.db = db;
    }

    public List<CostoRol> obtenerCostosVigentes() {
        List<CostoRol> res = new ArrayList<>();
        String query = "SELECT id_costo, id_rol, costo, fecha_inicio " +
                "FROM costo_roles ORDER BY fecha_inicio DESC";

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String id = rs.getString("id_costo");
                String rolId = rs.getString("id_rol");
                String costo_bd = rs.getString("costo");
                String limpio = costo_bd.replace("$", "").replace(",", "").trim();
                Double costo = Double.parseDouble(limpio);
                LocalDate fecha = rs.getDate("fecha_inicio").toLocalDate();

                res.add(new CostoRol(id, rolId, costo, fecha));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener los costos", e);
        }
        return res;
    }

    public List<CostoRol> obtenerCostosPorRol(String rolId) {
        List<CostoRol> res = new ArrayList<>();
        String query = "SELECT id_costo, costo, fecha_inicio FROM costo_roles WHERE id_rol = ?";

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, rolId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String id = rs.getString("id_costo");
                    String costo_bd = rs.getString("costo");
                    String limpio = costo_bd.replace("$", "").trim();
                    Double costo = Double.parseDouble(limpio);
                    LocalDate fecha = rs.getDate("fecha_inicio").toLocalDate();

                    res.add(new CostoRol(id, rolId, costo, fecha));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener los costos", e);
        }

        return res;
    }

    public CostoRol obtenerCostoPorRol(String rolId) {
        String query = "SELECT id_costo, costo, fecha_inicio " +
                        "FROM costo_roles WHERE id_rol = ? " +
                        "AND CURRENT_DATE BETWEEN fecha_inicio AND fecha_fin";

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, rolId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String id = rs.getString("id_costo");
                String costo_bd = rs.getString("costo");
                String limpio = costo_bd.replace("$", "").replace(",", "").trim();
                double costo = Double.parseDouble(limpio);
                LocalDate fecha = rs.getDate("fecha_inicio").toLocalDate();
                return new CostoRol(id, rolId, costo, fecha);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener costo por rol", e);
        }
        return null;
    }
 
    public CostoRol obtenerCostoPorRolPorFecha(String rolId, LocalDate fecha) {

        String query = """
            SELECT id_costo, costo, fecha_inicio 
            FROM costo_roles 
            WHERE id_rol = ?
            AND ? BETWEEN fecha_inicio AND fecha_fin
        """;

        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, rolId);
            ps.setDate(2, java.sql.Date.valueOf(fecha)); // <-- faltaba esto

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String id = rs.getString("id_costo");
                String costoBd = rs.getString("costo");
                double costo = Double.parseDouble(
                    costoBd.replace("$", "").replace(",", "").trim()
                );
                LocalDate fechaInicio = rs.getDate("fecha_inicio").toLocalDate();

                return new CostoRol(id, rolId, costo, fechaInicio);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener costo por rol", e);
        }

        return null;
    }

}