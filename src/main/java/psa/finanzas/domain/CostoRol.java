package java.psa.finanzas.domain;

import java.time.LocalDate;

public class CostoRol {
    private Rol rol;
    private double costo;
    private LocalDate fecha;

    public CostoRol(Rol rol, double costo, LocalDate fecha) {
        this.rol = rol;
        this.costo = costo;
        this.fecha = fecha;
    }

}
