package psa.finanzas.infrastructure.client;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import psa.finanzas.domain.Proyecto;
import psa.finanzas.infrastructure.repository.DBConnection;
import psa.finanzas.service.ConsumoAPIService;
import psa.finanzas.service.CreateCostoService;
import psa.finanzas.service.DeleteCostoService;
import psa.finanzas.service.UpdateCostoService;

import java.time.LocalDate;
import java.util.UUID;

    @Component
    public class AppRunner implements CommandLineRunner {

        private final DBConnection db;
        private final CreateCostoService serviceC;
        private final DeleteCostoService serviceD;
        private final UpdateCostoService serviceU;
        private final ConsumoAPIService api;

        public AppRunner(
                DBConnection db,
                CreateCostoService serviceC,
                DeleteCostoService serviceD,
                UpdateCostoService serviceU,
                ConsumoAPIService api
        ) {
            this.db = db;
            this.serviceC = serviceC;
            this.serviceD = serviceD;
            this.serviceU = serviceU;
            this.api = api;
        }

        @Override
        public void run(String... args) throws Exception {

            db.createTables();

            String id = UUID.randomUUID().toString();
            LocalDate hoy = LocalDate.now();
            LocalDate dentroDeUnMes = hoy.plusMonths(1);

            serviceC.crear_costo(id, hoy, dentroDeUnMes, "35.00", "Hola");
            serviceU.actualizarCosto(id, 30.0,hoy,dentroDeUnMes);

        }
    }


