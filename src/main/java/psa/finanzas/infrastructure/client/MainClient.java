package psa.finanzas.infrastructure.client;

import java.util.List;
import java.util.TimeZone;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;

import psa.finanzas.domain.CostoProyectoMes;
import psa.finanzas.domain.Proyecto;
import psa.finanzas.infrastructure.repository.DBConnection;
import psa.finanzas.service.ConsumoAPIService;
import psa.finanzas.service.CreateCostoService;
import psa.finanzas.service.DeleteCostoService;
import psa.finanzas.service.UpdateCostoService;
import psa.finanzas.service.CalculadoraCostoProyecto;

import java.time.LocalDate;
import java.util.UUID;

@SpringBootApplication
public class MainClient {
    public static void main(String[] args) {
        SpringApplication.run(MainClient.class, args);
        TimeZone.setDefault(TimeZone.getTimeZone("America/Argentina/Buenos_Aires"));
        DBConnection db = new DBConnection();
        CreateCostoService service_c = new CreateCostoService(db);
        DeleteCostoService service_d = new DeleteCostoService(db);
        UpdateCostoService service_u = new UpdateCostoService(db);
        String id = UUID.randomUUID().toString();
        LocalDate hoy = LocalDate.now();
        LocalDate dentroDeUnMes = hoy.plusMonths(1);
        ConsumoAPIService api = new ConsumoAPIService(new RestTemplate());
        try{
            db.create_tables();
            service_c.crear_costo(id,hoy, dentroDeUnMes, "35.00", "Uber");
            //service_d.borrar_costo(id);
            service_u.actualizarCosto(id, Double.valueOf(30) , LocalDate.parse("2025-01-01") , LocalDate.parse("2025-12-31"));
             
            List<Proyecto> proyectos = api.obtenerProyectos();
             /*for(Proyecto proyecto : proyectos){
                 proyecto.print();
             }
             
             CalculadoraCostoProyecto calculadoraCostoProyecto = new CalculadoraCostoProyecto();
             List<CostoProyectoMes> costoProyectoMes = calculadoraCostoProyecto.calcularCostoProyectos(proyectos);
             
             costoProyectoMes.forEach(costoProyectoMesIn -> {
            	 costoProyectoMesIn.print();
             });
*/
        }catch (Exception e){
            throw  new RuntimeException(e);
        }
    }
}