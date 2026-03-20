package model;

public class Asignatura {
    /**
     * Encapsulacion añadiendo getters and setter
     */
    private String nombre;

    public Asignatura(String nombre) {
        this.setNombre(nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
