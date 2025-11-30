package psa.finanzas.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Recurso {
    private String id;
    private String nombre;
    private String apellido;
    private String dni;
    private String rolId;

    public Recurso() {} 

    public Recurso(String id, String nombre, String apellido, String dni, String rolId) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.rolId = rolId;
    }

    // GETTERS Y SETTERS
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getRolId() { return rolId; }
    public void setRolId(String rolId) { this.rolId = rolId; }
}