package service;

import model.Alumno;
import model.Asignatura;
import model.Profesor;

public interface GestorMatriculass {
    void crearMatricula(Alumno alumno, Asignatura asignatura, Profesor profesor, double nota);

    void mostrarTodas();

    void mostrarAprobados();

    void subirNotaTodos(double puntos);

    double mediaGlobal();
}
