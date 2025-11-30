package psa.finanzas.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import psa.finanzas.domain.Recurso;
import psa.finanzas.service.ConsumoAPIService;

import java.util.List;

@RestController
@RequestMapping("/api/resources") // El Frontend llama a /api/resources
public class RecursoController {

    private final ConsumoAPIService consumoAPIService;

    public RecursoController(ConsumoAPIService consumoAPIService) {
        this.consumoAPIService = consumoAPIService;
    }

    @GetMapping
    public List<Recurso> obtenerRecursos() {
        // Usamos el servicio existente para traer los empleados reales
        return consumoAPIService.obtenerRecursos();
    }
}