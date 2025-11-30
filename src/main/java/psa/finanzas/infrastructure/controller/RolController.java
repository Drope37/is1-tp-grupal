package psa.finanzas.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import psa.finanzas.domain.Rol;
import psa.finanzas.service.ConsumoAPIService;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/roles")
public class RolController {

    private final ConsumoAPIService consumoAPIService;

    public RolController(ConsumoAPIService consumoAPIService) {
        this.consumoAPIService = consumoAPIService;
    }

    @GetMapping
    public List<Rol> obtenerRoles() {
        return consumoAPIService.obtenerRoles();
    }

    @GetMapping("/nombres")
    public List<String> obtenerNombreRoles() {
        List<Rol> roles = consumoAPIService.obtenerRoles();
        Set<String> nombresOrdenados = new TreeSet<>();

        for (Rol rol : roles) {
            if (rol != null && rol.getNombre() != null) {
                nombresOrdenados.add(rol.getNombre());
            }
        }

        return new ArrayList<>(nombresOrdenados);
    }

    @GetMapping("/experiencias")
    public List<String> obtenerExperienciasRoles() {
        List<Rol> roles = consumoAPIService.obtenerRoles();
        Set<String> experienciasOrdenadas = new TreeSet<>();

        for (Rol rol : roles) {
            if (rol != null && rol.getExperiencia() != null) {
                experienciasOrdenadas.add(rol.getExperiencia());
            }
        }

        return new ArrayList<>(experienciasOrdenadas);
    }
}
