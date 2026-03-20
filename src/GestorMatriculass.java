public interface GestorMatriculass {
    void crearMatricula(Alumno alumno, Asignatura asignatura, Profesor profesor, double nota);

    void mostrarTodas();

    void mostrarAprobados();

    void subirNotaTodos(double puntos);

    double mediaGlobal();
}
