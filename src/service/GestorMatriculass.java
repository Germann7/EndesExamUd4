package service;

import model.Alumno;
import model.Asignatura;
import model.Profesor;

public interface GestorMatriculass {
    /**
     *
     * @param alumno
     * @param asignatura
     * @param profesor
     * @param nota
     */
    /**
     *
     * Hago interface para quitar los if
     *
     */
    void crearMatricula(Alumno alumno, Asignatura asignatura, Profesor profesor, double nota);

    void mostrarTodas();

    void mostrarAprobados();

    void subirNotaTodos(double puntos);

    double mediaGlobal();
}
