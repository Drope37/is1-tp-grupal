package psa.finanzas.service;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

import org.springframework.web.client.RestTemplate;
import psa.finanzas.service.ConsumoAPIService;
import psa.finanzas.service.CostoRolService;
import java.time.format.DateTimeFormatter;
import psa.finanzas.domain.Proyecto;
import psa.finanzas.domain.RecursoHoras;
import psa.finanzas.infrastructure.repository.CostoRolRepository;
import psa.finanzas.infrastructure.repository.DBConnection;
import psa.finanzas.domain.CostoMes;
import psa.finanzas.domain.CostoProyectoMes;
import psa.finanzas.domain.CostoRol;
import java.time.format.TextStyle;
import java.util.Locale;

public class CalculadoraCostoProyecto {
    private DBConnection db;

	public CalculadoraCostoProyecto(DBConnection connection) {
        this.db = connection;
    }

	public List<CostoProyectoMes> calcularCostoProyectos(List<Proyecto> proyectos){
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		ConsumoAPIService api = new ConsumoAPIService(new RestTemplate());
		
		List<CostoProyectoMes> costosProyectoMes = new ArrayList<>();

		CostoRolRepository costoRolRepository = new CostoRolRepository(db);
		CostoRolService costoRolService = new CostoRolService(costoRolRepository);
		
		
		//para cada proyecto, consulto en la API las horas de los recursos
		proyectos.forEach(proyecto -> {
			List<CostoMes> costosMes = new ArrayList<>();
			double valorCostoTotal = 0;
			
			//consulto las horas para cada mes por cada proyecto
			for (int mes = 1; mes <= 12; mes++) {
				
				//obtengo la fecha de consulta según lo solicita la API AAAA-MM-DD
				LocalDate fecha = LocalDate.of(LocalDate.now().getYear(), mes, 1);
			    String mesFormateado = fecha.format(formatter);
			    String nombreMes = fecha.getMonth().getDisplayName(TextStyle.FULL, new Locale("es", "ES"));
			    
			    //consulto en la API las horas cargadas por los recursos para un proyecto en el mes
			    List<RecursoHoras> recursosHoras = api.consultarHorasProyectoMes(proyecto, mesFormateado);
			    
			    double valorCostoMes = 0;
			    
			    //calculo de valor de horas de rol x valor de la hora
			    for (RecursoHoras recursoHoras : recursosHoras) {
			    	CostoRol costoRol = costoRolService.obtenerCostoRol(recursoHoras.getIdRol());

					if (costoRol != null) {
						valorCostoMes += costoRol.getCosto() * recursoHoras.getHoras();
					}
					// Si no hay costo cargado para este rol, asumimos 0 y seguimos
					System.out.println("Alerta: No hay costo configurado para el rol " + recursoHoras.getIdRol());
			    }
			    
			    //guardo los costos para un mes
			    costosMes.add(new CostoMes(nombreMes, valorCostoMes));
			    
			    valorCostoTotal += valorCostoMes;
			    
			}

		    costosProyectoMes.add( new CostoProyectoMes(proyecto, costosMes ,  valorCostoTotal));

		});
		
		return costosProyectoMes;
	}
}
