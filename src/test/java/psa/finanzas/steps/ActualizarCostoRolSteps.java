package psa.finanzas.steps;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import psa.finanzas.service.CreateCostoService;
import psa.finanzas.service.UpdateCostoService;
import psa.finanzas.service.CostoRolService;
import psa.finanzas.domain.CostoRol;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Component
public class ActualizarCostoRolSteps {

    @Autowired
    private CreateCostoService createCostoService;

    @Autowired
    private UpdateCostoService updateCostoService;

    @Autowired
    private CostoRolService costoRolService;

    private String lastId;
    private String lastRol;

    @Cuando("actualizo el costo con id {string} a {double} para mes {int} año {int}")
    public void actualizo_el_costo(String id, double nuevoCosto, int mes, int anio) {
        this.lastId = id;
        try {
            updateCostoService.actualizarCosto(id, nuevoCosto, mes, anio);
        } catch (SQLException e) {
            fail("SQLException al actualizar costo: " + e.getMessage());
        }
    }

    @Entonces("debe existir una tarifa de {double} para el rol {string} con id {string}")
    public void debe_existir_tarifa_actualizada(double expectedCost, String rol, String id) {
        List<CostoRol> costos = costoRolService.obtenerCostosPorRol(rol);
        assertNotNull(costos, "CostoRolService devolvió null para obtenerCostosPorRol");

        // Buscamos el registro con el id esperado y comparamos su costo
        boolean encontrado = costos.stream().anyMatch(c -> {
            try {
                // Obtener id del CostoRol mediante reflexión (varios nombres posibles)
                String[] posiblesGettersId = {"getIdCosto", "getId", "getId_costo", "getIdCost", "getIdCostoRol"};
                String idObjStr = null;
                for (String getter : posiblesGettersId) {
                    try {
                        java.lang.reflect.Method mId = c.getClass().getMethod(getter);
                        Object idObj = mId.invoke(c);
                        if (idObj != null) {
                            idObjStr = String.valueOf(idObj);
                            break;
                        }
                    } catch (NoSuchMethodException ignored) {
                    }
                }
                if (idObjStr == null) {
                    fail("No se pudo determinar el id del CostoRol. Ajusta los getters en la clase CostoRol.");
                }
                if (!idObjStr.equals(id)) {
                    return false; // no es el registro que buscamos
                }

                // Obtener costo mediante reflexión
                java.lang.reflect.Method mCosto = c.getClass().getMethod("getCosto");
                Object costoObj = mCosto.invoke(c);

                double costoVal;
                if (costoObj instanceof Number) {
                    costoVal = ((Number) costoObj).doubleValue();
                } else {
                    String s = String.valueOf(costoObj);
                    s = s.replaceAll("[^0-9,\\.-]", "").replace(",", ".");
                    costoVal = Double.parseDouble(s);
                }

                // Comparación con tolerancia
                return Math.abs(expectedCost - costoVal) < 0.001;

            } catch (NoSuchMethodException nsme) {
                fail("La clase CostoRol no tiene método esperado (getCosto o getter de id): " + nsme.getMessage());
                return false;
            } catch (Exception ex) {
                fail("Error al verificar costo de CostoRol: " + ex.getMessage());
                return false;
            }
        });

        assertTrue(encontrado, String.format("No se encontró una tarifa %.2f para el rol %s con id %s", expectedCost, rol, id));
    }
}
