package model;

import java.util.ArrayList;

public class Curso {
    /**
     * Encapsualcion y añado getters and setters
     */
    private String nombre;
    private ArrayList<Alumno> alumnos;
    private ArrayList<Asignatura> asignaturas;
    private ArrayList<Profesor> profesores;

    public Curso(String nombre) {
        this.setNombre(nombre);
        setAlumnos(new ArrayList<>());
        setAsignaturas(new ArrayList<>());
        setProfesores(new ArrayList<>());
    }

    public void agregarAlumno(Alumno alumno) {
        getAlumnos().add(alumno);
    }

    public void agregarAsignatura(Asignatura asignatura) {
        getAsignaturas().add(asignatura);
    }

    public void agregarProfesor(Profesor profesor) {
        getProfesores().add(profesor);
    }

    /**
     * He extraido el metodo en los for para que fuera mas entendible
     */
    public void mostrarTodo() {
        System.out.println("CURSO: " + getNombre());

        extracted2();

        extracted1();

        extracted();
    }

    private void extracted2() {
        for (Alumno alumno : getAlumnos()) {
            System.out.println("model.Alumno: " + alumno.getNombre());
        }
    }

    private void extracted1() {
        for (Asignatura asignatura : getAsignaturas()) {
            System.out.println("model.Asignatura: " + asignatura.getNombre());
        }
    }

    private void extracted() {
        for (Profesor profesor : getProfesores()) {
            System.out.println("model.Profesor: " + profesor.getNombre());
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(ArrayList<Alumno> alumnos) {
        this.alumnos = alumnos;
    }

    public ArrayList<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    public void setAsignaturas(ArrayList<Asignatura> asignaturas) {
        this.asignaturas = asignaturas;
    }

    public ArrayList<Profesor> getProfesores() {
        return profesores;
    }

    public void setProfesores(ArrayList<Profesor> profesores) {
        this.profesores = profesores;
    }
}
