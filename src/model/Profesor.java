package model;

public class Profesor extends ProfesorSuperClase {
    /**
     * Encapsulacion y añado getters and setters
     */
    private String nombre;
    private String especialidad;

    public Profesor(String nombre, String especialidad) {
        this.setNombre(nombre);
        this.setEspecialidad(especialidad);
    }

    /**
     *
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @return
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     *
     * @param especialidad
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
