package psa.finanzas.steps;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import psa.finanzas.service.CreateCostoService;
import psa.finanzas.service.CostoRolService;
import psa.finanzas.domain.CostoRol;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Component
public class CrearCostoRolSteps {

    @Autowired
    private CreateCostoService createCostoService;

    @Autowired
    private CostoRolService costoRolService;

    private String lastId;
    private int lastMes;
    private int lastAnio;
    private String lastCost;
    private String lastRol;

    @Cuando("creo un costo con id {string}, mes {int}, año {int}, costo {string} y rol {string}")
    public void creo_un_costo(String id, int mes, int anio, String cost, String rol) {
        this.lastId = id;
        this.lastMes = mes;
        this.lastAnio = anio;
        this.lastCost = cost;
        this.lastRol = rol;

        try {
            createCostoService.crear_costo(id, mes, anio, cost, rol);
        } catch (SQLException e) {
            fail("SQLException al crear costo: " + e.getMessage());
        }
    }

    @Entonces("debe existir una tarifa de {string} para el rol {string}")
    public void debe_existir_una_tarifa_para_el_rol(String expectedCost, String rol) {
        List<CostoRol> costos = costoRolService.obtenerCostosPorRol(rol);
        assertNotNull(costos, "CostoRolService devolvió null para obtenerCostosPorRol");

        boolean encontrado = costos.stream().anyMatch(c -> {
            try {
                // Usamos reflexión para obtener el valor del getter getCosto() sin depender de su tipo exacto
                java.lang.reflect.Method m = c.getClass().getMethod("getCosto");
                Object costoObj = m.invoke(c);

                double costoVal;
                if (costoObj instanceof Number) {
                    costoVal = ((Number) costoObj).doubleValue();
                } else {
                    // Si viene como String u otro, limpiamos y parseamos
                    String s = String.valueOf(costoObj);
                    s = s.replaceAll("[^0-9,\\.-]", "").replace(",", ".");
                    costoVal = Double.parseDouble(s);
                }

                // Normalizamos expectedCost (ej. "$50" -> "50")
                String exp = expectedCost.replaceAll("[^0-9,\\.-]", "").replace(",", ".");
                double expectedVal = Double.parseDouble(exp);

                // Comparación con tolerancia para evitar problemas de punto flotante
                return Math.abs(expectedVal - costoVal) < 0.001;

            } catch (NoSuchMethodException nsme) {
                fail("La clase CostoRol no tiene método getCosto(): " + nsme.getMessage());
                return false;
            } catch (Exception ex) {
                fail("Error al leer costo de CostoRol: " + ex.getMessage());
                return false;
            }
        });

        assertTrue(encontrado, String.format("No se encontró una tarifa %s para el rol %s", expectedCost, rol));
    }
}
