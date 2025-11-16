package psa.finanzas.infrastructure.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import psa.finanzas.infrastructure.repository.DBConnection;
import psa.finanzas.service.CreateCostoService;
import psa.finanzas.service.DeleteCostoService;
import psa.finanzas.service.UpdateCostoService;

import java.time.LocalDate;
import java.util.UUID;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
        DBConnection db = new DBConnection();
        CreateCostoService service_c = new CreateCostoService(db);
        DeleteCostoService service_d = new DeleteCostoService(db);
        UpdateCostoService service_u = new UpdateCostoService(db);
        String id = UUID.randomUUID().toString();
        LocalDate hoy = LocalDate.now();
        LocalDate dentroDeUnMes = hoy.plusMonths(1);
        try{
            db.create_tables();
            service_c.crear_costo(id,hoy, dentroDeUnMes, "35.00", "Uber");
            //service_d.borrar_costo(id);
            service_u.actualizarCosto(id,"30.00");
        }catch (Exception e){
            throw  new RuntimeException(e);
        }
    }
}