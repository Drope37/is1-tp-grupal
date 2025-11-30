package psa.finanzas.domain;
import java.time.LocalDate;

public class CostoRol {
    private final String id;
    private final String rolId;
    private final double costo;
    private final LocalDate fecha;

    public CostoRol(String id, String rolId, double costo, LocalDate fecha) {
        this.id = id;
        this.rolId = rolId;
        this.costo = costo;
        this.fecha = fecha;
    }

    public String getId() { return id; }
    public String getRolId() { return rolId; }
    public double getCosto() { return costo; }
    public LocalDate getFecha() { return fecha; }

}