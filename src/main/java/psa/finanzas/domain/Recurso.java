package psa.finanzas.domain;

public class Recurso {
    private final String id;
    private String nombre;
    private String apellido;
    private int dni;
    private Rol rol;

    public Recurso(String id, String nombre, String apellido, int dni, Rol rol) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.rol = rol;
    }

    public String getId() {
        return id;
    }
}
