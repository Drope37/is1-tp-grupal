package psa.finanzas.domain;

import java.time.LocalDate;

public class CostoRolDTO {
    private final String nombreRol;
    private final String experiencia;
    private final double costo;
    private final LocalDate fecha;

    public CostoRolDTO(String nombreRol,String experiencia, double costo, LocalDate fecha) {
        this.nombreRol = nombreRol;
        this.experiencia = experiencia;
        this.costo = costo;
        this.fecha = fecha;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public String getExperiencia() {
        return experiencia;
    }

    public double getCosto() {
        return costo;
    }

    public LocalDate getFecha() {
        return fecha;
    }


}
