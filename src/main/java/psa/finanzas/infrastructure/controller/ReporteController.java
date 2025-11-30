package psa.finanzas.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import psa.finanzas.domain.CostoProyectoMes;
import psa.finanzas.domain.Proyecto;
import psa.finanzas.infrastructure.repository.DBConnection;
import psa.finanzas.service.CalculadoraCostoProyecto;
import psa.finanzas.service.ConsumoAPIService;

import java.util.List;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {
    
    private final ConsumoAPIService consumoAPIService;
    private final DBConnection dbConnection;

    public ReporteController(ConsumoAPIService consumoAPIService, DBConnection dbConnection) {
        this.consumoAPIService = consumoAPIService;
        this.dbConnection = dbConnection;
    }

    @GetMapping("/mensual")
    public List<CostoProyectoMes> obtenerReporteMensual() {
        List<Proyecto> proyectos = consumoAPIService.obtenerProyectos();

        CalculadoraCostoProyecto calculadora = new CalculadoraCostoProyecto(dbConnection);
        
        int anio = 2025;
        return calculadora.calcularCostoProyectos(proyectos, anio);
    }
}
