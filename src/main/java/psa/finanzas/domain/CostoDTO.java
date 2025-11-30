package psa.finanzas.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class CostoDTO {
    private String nombre;
    private String experiencia;
    private String costo;
    private int mes;
    private int anio;

    // Constructor vacío necesario para Spring
    public CostoDTO() {}

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nom) { this.nombre = nom; }

    public String getExperiencia() { return experiencia; }
    public void setExperiencia(String exp) { this.experiencia = exp; }

    public String getCosto() { return costo; }
    public void setCosto(String costo) { this.costo = costo; }

    public int getMes() { return mes; }
    public void setMes(int mes) { this.mes = mes; }

    public int getAnio() { return this.anio; }
    public void setAnio(int anio) { this.anio = anio; }
}
