package psa.finanzas.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class CostoDTO {
    private String rolId;
    private String seniority;
    private String costo;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaInicio;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaFin;

    // Constructor vacío necesario para Spring
    public CostoDTO() {}

    // Getters y Setters
    public String getRolId() { return rolId; }
    public void setRolId(String rolId) { this.rolId = rolId; }

    public String getSeniority() { return seniority; }
    public void setSeniority(String seniority) { this.seniority = seniority; }

    public String getCosto() { return costo; }
    public void setCosto(String costo) { this.costo = costo; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
}
