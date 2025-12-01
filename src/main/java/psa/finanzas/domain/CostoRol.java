package psa.finanzas.domain;

import java.time.LocalDate;

public class CostoRol extends Costo {
    private final String rolId;

    public CostoRol(String id, String rolId, double costo, LocalDate fecha) {
        super(id, costo, fecha);
        this.rolId = rolId;
    }

    public String getRolId() {
        return rolId;
    }
}
