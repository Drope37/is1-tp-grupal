package psa.finanzas.domain;

import java.time.LocalDate;

public class Costo {
    private final String id;
    private final double costo;
    private final LocalDate fecha;
    
    public Costo(String id, double costo, LocalDate fecha) {
        this.id = id;
        this.costo = costo;
        this.fecha = fecha;
    }

    public String getId() { return id; }
    public double getCosto() { return costo; }
    public LocalDate getFecha() { return fecha; }
}
