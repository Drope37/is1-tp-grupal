package psa.finanzas.infrastructure.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import psa.finanzas.infrastructure.repository.DBConnection;
import psa.finanzas.service.CreateCostoService;

import java.time.LocalDate;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
        DBConnection db = new DBConnection();
        CreateCostoService service_c = new CreateCostoService(db);

        LocalDate hoy = LocalDate.now();
        LocalDate dentroDeUnMes = hoy.plusMonths(1);
        try{
            db.create_tables();
            service_c.crear_costo(hoy, dentroDeUnMes, "35.00", "Uber");
        }catch (Exception e){
            throw  new RuntimeException(e);
        }
    }
}