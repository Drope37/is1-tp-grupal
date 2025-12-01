package psa.finanzas.steps;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import psa.finanzas.infrastructure.repository.DBConnection;
import psa.finanzas.service.ConsumoAPIService;
import psa.finanzas.service.CalculadoraCostoProyecto;
import psa.finanzas.domain.Proyecto;
import psa.finanzas.domain.CostoProyectoMes;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@Component
public class CalculadoraCostoProyectoSteps {

    @Autowired
    private DBConnection dbConnection;

    @Autowired
    private ConsumoAPIService consumoAPIService;

    private List<Proyecto> proyectos;
    private List<CostoProyectoMes> resultados;

    @Dado("que obtengo los proyectos disponibles")
    public void que_obtengo_los_proyectos_disponibles() {
        proyectos = consumoAPIService.obtenerProyectos();
        assertNotNull(proyectos, "La lista de proyectos no debe ser null");
        assertFalse(proyectos.isEmpty(), "No se obtuvieron proyectos desde la API");
    }

    @Cuando("calculo los costos anuales para el año {int}")
    public void calculo_los_costos_anuales_para_el_anio(int anio) {
        CalculadoraCostoProyecto calculadora = new CalculadoraCostoProyecto(dbConnection);
        resultados = calculadora.calcularCostoProyectos(proyectos, anio);
    }

    @Entonces("debe existir al menos un costo calculado y el costo total del proyecto con id {string} debe ser mayor o igual a {double}")
    public void debe_existir_al_menos_un_costo_y_verificar_total(String proyectoId, double minimo) {
        assertNotNull(resultados, "Resultados de la calculadora no deben ser null");
        assertFalse(resultados.isEmpty(), "La calculadora no devolvió ningún costo por proyecto");

        Optional<CostoProyectoMes> opt = resultados.stream().filter(cp -> {
            try {
                Object proyectoObj = null;
                try { proyectoObj = cp.getClass().getMethod("getProyecto").invoke(cp); }
                catch (NoSuchMethodException e1) {
                    try { proyectoObj = cp.getClass().getMethod("getProject").invoke(cp); }
                    catch (NoSuchMethodException e2) { return false; }
                }
                if (proyectoObj == null) return false;
                Object idObj = proyectoObj.getClass().getMethod("getId").invoke(proyectoObj);
                return idObj != null && String.valueOf(idObj).equals(proyectoId);
            } catch (Exception ex) {
                fail("Error verificando id de proyecto en resultado: " + ex.getMessage());
                return false;
            }
        }).findFirst();

        assertTrue(opt.isPresent(), "No se encontró resultado para el proyecto con id " + proyectoId);

        CostoProyectoMes encontrado = opt.get();
        double totalVal;
        try {
            String[] posibles = {"getCostoTotal", "getTotal", "getValorTotal", "getTotalCosto", "getValor"};
            Object valObj = null;
            for (String g : posibles) {
                try {
                    valObj = encontrado.getClass().getMethod(g).invoke(encontrado);
                    if (valObj != null) break;
                } catch (NoSuchMethodException ignored) { }
            }
            if (valObj == null) fail("No se encontró getter de total en CostoProyectoMes");

            if (valObj instanceof Number) {
                totalVal = ((Number) valObj).doubleValue();
            } else {
                String s = String.valueOf(valObj).replaceAll("[^0-9,\\.-]", "").replace(",", ".");
                totalVal = Double.parseDouble(s);
            }
        } catch (Exception ex) {
            fail("Error leyendo total del CostoProyectoMes: " + ex.getMessage());
            return;
        }

        assertTrue(totalVal >= minimo, String.format("El total %.2f es menor que el mínimo esperado %.2f", totalVal, minimo));
    }
}