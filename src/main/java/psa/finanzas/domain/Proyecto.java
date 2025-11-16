package psa.finanzas.domain;

public class Proyecto {
    private final String id;
    private final String nombre;
    private final String descripcion;

    public Proyecto(String id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getId() {
        return id;
    }

    public void print() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Descripción: " + descripcion);
    }
}
