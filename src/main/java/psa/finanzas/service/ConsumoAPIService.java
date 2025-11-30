package psa.finanzas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import psa.finanzas.domain.Proyecto;
import psa.finanzas.domain.Recurso;
import psa.finanzas.domain.Rol;
import psa.finanzas.domain.RecursoHoras;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class ConsumoAPIService {
    private static final String BASE_URL = "https://anypoint.mulesoft.com/mocking/api/v1/sources/exchange/assets/32c8fe38-22a6-4fbb-b461-170dfac937e4";
    private static final String PROYECTO_ENDPOINT = BASE_URL + "/proyectos-api/1.0.0/m/proyectos";
    private static final String RECURSO_ENDPOINT = BASE_URL + "/recursos-api/1.0.1/m/recursos";
    private static final String ROL_ENDPOINT = BASE_URL + "/roles-api/1.0.0/m/roles";
    private static final String HORAS_PROYECTO_MES = "https://tpg-squad-5-2025-2c.onrender.com/resources-time-by-project-id-year-and-month/";
    private static final String ROL_INEX_CREATE = "Se intentó agregar un costo asignado a un rol que no existe";
    private final RestTemplate clienteRest;
    private final int CANT_ARGS_ROL_COMPLETO = 2;

    @Autowired
    public ConsumoAPIService(RestTemplate clienteRest) {
        this.clienteRest = clienteRest;
    }

    public List<Proyecto> obtenerProyectos() {
        Proyecto[] res = clienteRest.getForObject(PROYECTO_ENDPOINT, Proyecto[].class);
        return Arrays.asList(res);
    }

    public List<Recurso> obtenerRecursos() {
        Recurso[] res = clienteRest.getForObject(RECURSO_ENDPOINT, Recurso[].class);
        return Arrays.asList(res);
    }

    public List<Rol> obtenerRoles() {
        Rol[] res = clienteRest.getForObject(ROL_ENDPOINT, Rol[].class);
        return Arrays.asList(res);
    }

    public String obtenerIdRol(String nombre, String experiencia) {
       List<Rol> roles = obtenerRoles();
       Optional<Rol> rol = roles.stream().filter(r -> r.getNombre().equals(nombre)
               && r.getExperiencia().equals(experiencia)).findFirst();
       if (rol.isEmpty()){
           throw new IllegalArgumentException(ROL_INEX_CREATE);
       }
       return rol.get().getId();
    }

    public String[] obtenerNombreRolPorId(String id){
        List<Rol> roles = obtenerRoles();
        Optional<Rol> rol = roles.stream().filter(r -> r.getId().equals(id)).findFirst();
        if (rol.isEmpty()){
            throw new IllegalArgumentException(ROL_INEX_CREATE);
        }
        Rol rolFinal = rol.get();
        String[] resultado = new String[CANT_ARGS_ROL_COMPLETO];
        resultado[0] = rolFinal.getNombre();
        resultado[1] = rolFinal.getExperiencia();
        return resultado;
    }

    public List<RecursoHoras> consultarHorasProyectoMes(Proyecto proyecto, String mes){
		String url = HORAS_PROYECTO_MES + proyecto.getId() + '/' + mes;	
    	RecursoHoras[] res = clienteRest.getForObject(url, RecursoHoras[].class);
        return Arrays.asList(res);
    }
}
