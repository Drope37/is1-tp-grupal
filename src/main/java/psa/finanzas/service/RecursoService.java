package psa.finanzas.service;

import org.springframework.stereotype.Service;
import java.psa.finanzas.domain.Recurso;

@Service
public class RecursoService {
    private final ConsumoAPIService consumoAPIService;

    public RecursoService(ConsumoAPIService consumoAPIService) {
        this.consumoAPIService = consumoAPIService;
    }

    private Recurso obtenerRecurso(String recursoId) {
        return consumoAPIService.obtenerRecursos().stream().filter(recurso -> recurso.getId().equals(recursoId)).findFirst().orElseThrow(() -> new IllegalArgumentException("No existe el recurso con ID: " + recursoId));
    }


}
