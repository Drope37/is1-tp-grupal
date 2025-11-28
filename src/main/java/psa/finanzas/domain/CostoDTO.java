package psa.finanzas.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class CostoDTO {
    private String rolId;
    private String seniority;
    private String costo;
    private int mes;
    private int anio;

    // Constructor vacío necesario para Spring
    public CostoDTO() {}

    // Getters y Setters
    public String getRolId() { return rolId; }
    public void setRolId(String rolId) { this.rolId = rolId; }

    public String getSeniority() { return seniority; }
    public void setSeniority(String seniority) { this.seniority = seniority; }

    public String getCosto() { return costo; }
    public void setCosto(String costo) { this.costo = costo; }

    public int getMes() { return mes; }
    public void setMes(int mes) { this.mes = mes; }

    public int getAnio() { return this.anio; }
    public void setAnio(int anio) { this.anio = anio; }
}
