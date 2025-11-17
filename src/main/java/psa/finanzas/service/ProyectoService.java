package psa.finanzas.service;

import org.springframework.stereotype.Service;
import psa.finanzas.domain.Proyecto;

@Service
public class ProyectoService {
    private final ConsumoAPIService consumoAPIService;

    public ProyectoService(ConsumoAPIService consumoAPIService) {
        this.consumoAPIService = consumoAPIService;
    }

    private Proyecto obtenerRecurso(String proyectoId) {
        return consumoAPIService.obtenerProyectos().stream().filter(proyecto -> proyecto.getId().equals(proyectoId)).findFirst().orElseThrow(() -> new IllegalArgumentException("No existe el proyecto con ID: " + proyectoId));
    }


}
