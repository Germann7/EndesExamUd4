package App;

import model.Alumno;
import model.Asignatura;
import model.Profesor;
import service.GestorMatriculas;

public class Main {

    public static void main(String[] args) {

        Curso curso = new Curso("1 DAM");

        Alumno alumno_1 = new Alumno("Carlos", 20);
        Alumno alumno_2 = new Alumno("Ana", 22);

        Profesor profesor_1 = new Profesor("Juan", "Matematicas");
        Profesor profesor_2 = new Profesor("Laura", "Programacion");

        Asignatura asignatura_1 = new Asignatura("Matematicas");
        Asignatura asignatura_2 = new Asignatura("Programacion");

        curso.agregarAlumno(alumno_1);
        curso.agregarAlumno(alumno_2);
        curso.agregarProfesor(profesor_1);
        curso.agregarProfesor(profesor_2);
        curso.agregarAsignatura(asignatura_1);
        curso.agregarAsignatura(asignatura_2);

        GestorMatriculas gestor = new GestorMatriculas();

        gestor.crearMatricula(alumno_1, asignatura_1, profesor_1, 7);
        gestor.crearMatricula(alumno_1, asignatura_2, profesor_2, 4);
        gestor.crearMatricula(alumno_2, asignatura_1, profesor_1, 9);

        curso.mostrarTodo();

        System.out.println("------ MATRÍCULAS ------");
        gestor.mostrarTodas();

        System.out.println("------ APROBADOS ------");
        gestor.mostrarAprobados();

        System.out.println("Media global: " + gestor.mediaGlobal());

        gestor.subirNotaTodos(1);

        System.out.println("------ TRAS SUBIR NOTAS ------");
        gestor.mostrarTodas();
    }
}
