package psa.finanzas.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import psa.finanzas.domain.Proyecto;
import psa.finanzas.service.ConsumoAPIService;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {

    private final ConsumoAPIService consumoAPIService;

    public ProyectoController(ConsumoAPIService consumoAPIService) {
        this.consumoAPIService = consumoAPIService;
    }

    @GetMapping
    public List<Proyecto> obtenerProyectos() {
        // Llama al servicio que consulta la API externa de PSA
        return consumoAPIService.obtenerProyectos();
    }
}
