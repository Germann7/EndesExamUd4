package model;

public class MatriculaSuperClase {
    public void mostrar() {
        System.out.println(getAlumno().getNombre() + " - " +
                getAsignatura().getNombre() + " - " +
                getProfesor().getNombre() + " - Nota: " + getNota());
    }

    private String getNota() {
        return null;
    }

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
