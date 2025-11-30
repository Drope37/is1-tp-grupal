package psa.finanzas.domain;

public class Rol {
    private String id;
    private String nombre;
    private String experiencia;

    public Rol(String id, String nombre, String experiencia) {
        this.id = id;
        this.nombre = nombre;
        this.experiencia = experiencia;
    }
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getExperiencia() {
        return experiencia;
    }



}
