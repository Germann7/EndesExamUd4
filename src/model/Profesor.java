package model;

public class Profesor extends ProfesorSuperClase {

    private String nombre;
    private String especialidad;

    public Profesor(String nombre, String especialidad) {
        this.setNombre(nombre);
        this.setEspecialidad(especialidad);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
