package service;

import model.Alumno;
import model.Asignatura;
import model.Matricula;
import model.Profesor;

import java.util.ArrayList;

public class GestorMatriculas implements GestorMatriculass {
    /**
     * A los valores como por ejemplo 10 o 0 le hemos extraido una constante
     *
     */
    public static final int APROBADO_JUSTO = 5;
    public static final int MAXIMA_NOTA = 10;
    public static final int NOTA_MAS_BAJA = 0;
    /**
     * Hago encapsulación y añado getters and setters
     */
    private ArrayList<Matricula> matriculas;

    public GestorMatriculas() {
        setMatriculas(new ArrayList<>());
    }

    /**
     *
     * @param alumno
     * @param asignatura
     * @param profesor
     * @param nota
     */
    /**
     * Añado @Override para diferenciaer mejor y sea mas legible
     *
     */
    @Override
    public void crearMatricula(Alumno alumno, Asignatura asignatura, Profesor profesor, double nota) {

        if (nota < 0) {
            nota = 0;
        }
        Matricula m = new Matricula(alumno, asignatura, profesor, nota);

        getMatriculas().add(m);

        alumno.matricular(m);
    }

    @Override
    public void mostrarTodas() {
        MostrarTodas();
    }

    private void MostrarTodas() {
        for (Matricula m : getMatriculas()) {
            System.out.println(
                m.getAlumno().getNombre() + " - " +
                        m.getAsignatura().getNombre() + " - " +
                        m.getProfesor().getNombre() + " - " +
                        m.getNota()
            );
        }
    }

    @Override
    public void mostrarAprobados() {
        MostrarAprobados();
    }

    private void MostrarAprobados() {
        for (Matricula m : getMatriculas()) {
            if (m.getNota() >= APROBADO_JUSTO) {
                System.out.println("APROBADO: " + m.getAlumno().getNombre());
            }
        }
    }

    @Override
    public void subirNotaTodos(double puntos) {
        SubirNotaTodos(puntos);
    }

    private void SubirNotaTodos(double puntos) {
        for (Matricula m : getMatriculas()) {
            m.setNota(m.getNota() + puntos);

            if (m.getNota() > MAXIMA_NOTA) {
                m.setNota(GestorMatriculas.MAXIMA_NOTA);
            }
        }
    }

    @Override
    public double mediaGlobal() {
        double suma = NOTA_MAS_BAJA;

        suma = getSuma(suma);

        if (getMatriculas().isEmpty()) return GestorMatriculas.NOTA_MAS_BAJA;

        return suma / getMatriculas().size();
    }

    private double getSuma(double suma) {
        for (Matricula m : getMatriculas()) {
            suma += m.getNota();
        }
        return suma;
    }

    public ArrayList<Matricula> getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(ArrayList<Matricula> matriculas) {
        this.matriculas = matriculas;
    }
}
