package psa.finanzas.infrastructure.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import psa.finanzas.domain.CostoRol;
import psa.finanzas.domain.CostoDTO;
import psa.finanzas.service.ConsumoAPIService;
import psa.finanzas.service.CostoRolService;
import psa.finanzas.service.CreateCostoService;
import psa.finanzas.service.UpdateCostoService;
import psa.finanzas.service.DeleteCostoService;

import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.sql.SQLException;

@RestController
@RequestMapping("/api/costos-rol")
public class CostoRolController {
    
    private final CostoRolService costoRolService;
    private final CreateCostoService createCostoService;
    private final UpdateCostoService updateCostoService;
    private final DeleteCostoService deleteCostoService;
    private final ConsumoAPIService consumoApiService;

    public CostoRolController(
        CostoRolService s, 
        CreateCostoService c, 
        UpdateCostoService u, 
        DeleteCostoService d, 
        ConsumoAPIService a
    ) {
        this.costoRolService = s;
        this.createCostoService = c;
        this.updateCostoService = u;
        this.deleteCostoService = d;
        this.consumoApiService = a;
    }

    @GetMapping
    public List<CostoRol> obtenerCostosRol() {
        return costoRolService.obtenerCostosVigentes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerCostosRolPorId(@PathVariable String id) {
        try {
            List<CostoRol> costos = costoRolService.obtenerCostosPorRol(id);

            if (costos == null || costos.isEmpty()) {
                return ResponseEntity.status(404)
                        .body(Map.of("error", "No se encontraron costos para el rol " + id));
            }

            return ResponseEntity.ok(costos);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", e.getMessage()));
        }
    }
    
    @PostMapping
    public ResponseEntity<?> crearCosto(@RequestBody CostoDTO request) {
        try {
            String idNuevo = UUID.randomUUID().toString();
            String idRol = consumoApiService.obtenerIdRol(request.getNombre(), request.getExperiencia());
            createCostoService.crear_costo(idNuevo, request.getMes(), request.getAnio(), request.getCosto(), idRol);
            return ResponseEntity.ok(Map.of("message", "Costo creado", "id", idNuevo));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCosto(@PathVariable String id, @RequestBody CostoDTO request) {
    	Double costo = Double.valueOf(request.getCosto());
        try {
            updateCostoService.actualizarCosto(
                id, 
                costo, 
                request.getMes(),
                request.getAnio()
            );
            return ResponseEntity.ok(Map.of("message", "Costo actualizado correctamente"));
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Error BD: " + e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCosto(@PathVariable String id) {
        try {
            deleteCostoService.borrar_costo(id);
            return ResponseEntity.noContent().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Error al eliminar: " + e.getMessage()));
        }
    }
}