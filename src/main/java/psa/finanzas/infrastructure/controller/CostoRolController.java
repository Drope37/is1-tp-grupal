package psa.finanzas.infrastructure.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import psa.finanzas.domain.CostoRol;
import psa.finanzas.domain.CostoDTO;
import psa.finanzas.service.CostoRolService;
import psa.finanzas.service.CreateCostoService;
import psa.finanzas.service.UpdateCostoService;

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

    public CostoRolController(CostoRolService s, CreateCostoService c, UpdateCostoService u) {
        this.costoRolService = s;
        this.createCostoService = c;
        this.updateCostoService = u;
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
    
    /*
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerCostoRolPorId(@PathVariable String id) {
        try {
            CostoRol costo = costoRolService.obtenerCostoRol(id);

            if (costo == null) {
                return ResponseEntity.status(404).body(Map.of("error", "Costo no encontrado"));
            }

            return ResponseEntity.ok(costo);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
        }
    }*/
    
    @PostMapping
    public ResponseEntity<?> crearCosto(@RequestBody CostoDTO request) {
        try {
            String idNuevo = UUID.randomUUID().toString();
            String nombreRolCompleto = request.getRolId() + " " + request.getSeniority();
            createCostoService.crear_costo(idNuevo, request.getFechaInicio(), request.getFechaFin(), request.getCosto(), nombreRolCompleto);
            return ResponseEntity.ok(Map.of("message", "Costo creado", "id", idNuevo));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
        }
    }

    // --- NUEVO ENDPOINT PARA EDITAR ---
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCosto(@PathVariable String id, @RequestBody CostoDTO request) {
    	Double costo = Double.valueOf(request.getCosto());
        try {
            updateCostoService.actualizarCosto(
                id, 
                costo, 
                request.getFechaInicio(), 
                request.getFechaFin()
            );
            return ResponseEntity.ok(Map.of("message", "Costo actualizado correctamente"));
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Error BD: " + e.getMessage()));
        }
    }
}