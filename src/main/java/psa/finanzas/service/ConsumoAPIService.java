package psa.finanzas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import psa.finanzas.config.RestTemplateConfig;
import java.psa.finanzas.domain.Proyecto;
import java.psa.finanzas.domain.Recurso;
import java.psa.finanzas.domain.Rol;
import java.util.Arrays;
import java.util.List;

@Service
public class ConsumoAPIService {
    private static final String BASE_URL = "https://anypoint.mulesoft.com/mocking/api/v1/sources/exchange/assets/32c8fe38-22a6-4fbb-b461-170dfac937e4";
    private static final String PROYECTO_ENDPOINT = BASE_URL + "/proyectos-api/1.0.0/m/proyectos";
    private static final String RECURSO_ENDPOINT = BASE_URL + "/recursos-api/1.0.1/m/recursos";
    private static final String ROL_ENDPOINT = BASE_URL + "/roles-api/1.0.0/m/roles";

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
}
