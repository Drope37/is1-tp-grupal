package psa.finanzas.steps;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class EjemploSteps {

    private int valor;

    @Dado("un valor inicial igual a {int}")
    public void un_valor_inicial_igual_a(int inicial) {
        this.valor = inicial;
    }

    @Cuando("incremento el valor en {int}")
    public void incremento_el_valor_en(int incremento) {
        this.valor += incremento;
    }

    @Entonces("el valor resultante debe ser {int}")
    public void el_valor_resultante_debe_ser(int esperado) {
        assertEquals(esperado, this.valor);
    }
}
