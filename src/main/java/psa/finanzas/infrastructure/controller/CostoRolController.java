package psa.finanzas.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import psa.finanzas.domain.CostoRol;
import psa.finanzas.service.CostoRolService;

import java.util.List;

@RestController
@RequestMapping("/api/costos-rol")
public class CostoRolController {
    private final CostoRolService costoRolService;

    public CostoRolController(CostoRolService costoRolService) {
        this.costoRolService = costoRolService;
    }

    @GetMapping
    public List<CostoRol> obtenerCostosRol() {
        return costoRolService.obtenerCostosVigentes();
    }

    @GetMapping("/{idRol}")
    public CostoRol obtenerCostoPorRol(@PathVariable String idRol) {
        return costoRolService.obtenerCostoRol(idRol);
    }
}
