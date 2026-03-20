package model;

public class MatriculaSuperClase {
    /**
     * Creo una superclase ya que hay varios valores que se repiten
     */
    public void mostrar() {

        System.out.println(getAlumno().getNombre() + " - " +
                getAsignatura().getNombre() + " - " +
                getProfesor().getNombre() + " - Nota: " + getNota());
    }

    private String getNota() {
        return null;
    }

    /**
     *
     * @return
     */
    private Alumno getProfesor() {
        return null;
    }

    private Alumno getAsignatura() {
        return null;
    }

    private Alumno getAlumno() {
        return null;
    }
}
