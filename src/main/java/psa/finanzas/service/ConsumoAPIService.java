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

@Service
public class ConsumoAPIService {
    private static final String BASE_URL = "https://anypoint.mulesoft.com/mocking/api/v1/sources/exchange/assets/32c8fe38-22a6-4fbb-b461-170dfac937e4";
    private static final String PROYECTO_ENDPOINT = BASE_URL + "/proyectos-api/1.0.0/m/proyectos";
    private static final String RECURSO_ENDPOINT = BASE_URL + "/recursos-api/1.0.1/m/recursos";
    private static final String ROL_ENDPOINT = BASE_URL + "/roles-api/1.0.0/m/roles";
    private static final String HORAS_PROYECTO_MES = "/recursos-api/1.0.1/m/recursos";

    private final RestTemplate clienteRest;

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
    
    /*TODO: cuando se tenga el servicio, reemplazamos el llamado*/
    public List<RecursoHoras> consultarHorasProyectoMes(Proyecto proyecto, String mes){
    	List<RecursoHoras> recursoHoras = new ArrayList<>();
    	
    	recursoHoras.add( new RecursoHoras("ff14a491-e26d-4092-86ea-d76f20c165d1", "1f14a491-e26d-4092-86ea-d76f20c165d1" , 40));
    	recursoHoras.add( new RecursoHoras("a21147f8-6538-46d8-95ac-9ddf95ff8c29", "6e6ecd47-fa18-490e-b25a-c9101a398b6d" , 60));
    	
    	return recursoHoras;
    }
}
