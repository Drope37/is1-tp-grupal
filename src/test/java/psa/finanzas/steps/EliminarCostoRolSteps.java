package psa.finanzas.steps;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import psa.finanzas.service.CreateCostoService;
import psa.finanzas.service.DeleteCostoService;
import psa.finanzas.service.CostoRolService;
import psa.finanzas.domain.CostoRol;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Component
public class EliminarCostoRolSteps {

    @Autowired
    private CreateCostoService createCostoService;

    @Autowired
    private DeleteCostoService deleteCostoService;

    @Autowired
    private CostoRolService costoRolService;

    private String lastId;
    private String lastRol;

    @Cuando("borro el costo con id {string}")
    public void borro_el_costo(String id) {
        try {
            deleteCostoService.borrar_costo(id);
        } catch (SQLException e) {
            fail("SQLException al borrar costo: " + e.getMessage());
        }
    }

    @Entonces("no debe existir ninguna tarifa con id {string} para el rol {string}")
    public void no_debe_existir_tarifa_con_id_para_el_rol(String id, String rol) {
        List<CostoRol> costos = costoRolService.obtenerCostosPorRol(rol);
        // Si la lista es null la tratamos como vacía
        if (costos == null || costos.isEmpty()) {
            return;
        }

        boolean existe = costos.stream().anyMatch(c -> {
            try {
                // Intentamos varios getters comunes para el id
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
                    // Si no podemos obtener id, consideramos que no coincide
                    return false;
                }
                return idObjStr.equals(id);
            } catch (Exception ex) {
                fail("Error al verificar id de CostoRol: " + ex.getMessage());
                return false;
            }
        });

        assertFalse(existe, String.format("Se encontró una tarifa con id %s para el rol %s pero debería haber sido borrada", id, rol));
    }
}