package psa.finanzas.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import psa.finanzas.domain.Recurso;
import psa.finanzas.domain.Rol;
import psa.finanzas.infrastructure.repository.DBConnection;
import psa.finanzas.service.ConsumoAPIService;

import java.util.List;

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
}
