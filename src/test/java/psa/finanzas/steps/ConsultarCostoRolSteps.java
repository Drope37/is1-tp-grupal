package psa.finanzas.steps;

import io.cucumber.java.es.Dado;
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
public class ConsultarCostoRolSteps {

    @Autowired
    private CreateCostoService createCostoService;

    @Autowired
    private CostoRolService costoRolService;

    private List<CostoRol> resultados;

    @Dado("que existe una tarifa con id {string}, mes {int}, año {int}, costo {string} y rol {string}")
    public void existe_una_tarifa(String id, int mes, int anio, String cost, String rol) {
        try {
            // Reutilizamos el servicio de creación para garantizar la precondición
            createCostoService.crear_costo(id, mes, anio, cost, rol);
        } catch (SQLException e) {
            fail("SQLException al crear la tarifa de precondición: " + e.getMessage());
        }
    }

    @Cuando("consulto los costos para el rol {string}")
    public void consulto_los_costos_para_el_rol(String rol) {
        resultados = costoRolService.obtenerCostosPorRol(rol);
    }

    @Entonces("debo ver una tarifa de {string} en la lista de resultados")
    public void debo_ver_una_tarifa_en_la_lista(String expectedCost) {
        assertNotNull(resultados, "CostoRolService devolvió null al consultar costos por rol");

        boolean encontrado = resultados.stream().anyMatch(c -> {
            try {
                java.lang.reflect.Method m = c.getClass().getMethod("getCosto");
                Object costoObj = m.invoke(c);

                double costoVal;
                if (costoObj instanceof Number) {
                    costoVal = ((Number) costoObj).doubleValue();
                } else {
                    String s = String.valueOf(costoObj);
                    s = s.replaceAll("[^0-9,\\.-]", "").replace(",", ".");
                    costoVal = Double.parseDouble(s);
                }

                String exp = expectedCost.replaceAll("[^0-9,\\.-]", "").replace(",", ".");
                double expectedVal = Double.parseDouble(exp);

                return Math.abs(expectedVal - costoVal) < 0.001;

            } catch (NoSuchMethodException nsme) {
                fail("La clase CostoRol no tiene método getCosto(): " + nsme.getMessage());
                return false;
            } catch (Exception ex) {
                fail("Error al leer costo de CostoRol: " + ex.getMessage());
                return false;
            }
        });

        assertTrue(encontrado, String.format("No se encontró una tarifa %s en los resultados", expectedCost));
    }
}
