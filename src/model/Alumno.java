package model;

import java.util.ArrayList;

public class Alumno{
    /**
     * Aqui hemos hecho una encapsulacion añadiendo get y setters
     */
    private String nombre;
    private int edad;
    private ArrayList<Matricula> matriculas;

    public Alumno(String nombre, int edad) {
        this.setNombre(nombre);
        this.setEdad(edad);
        this.setMatriculas(new ArrayList<>());
    }

    public void matricular(Matricula m) {
        getMatriculas().add(m);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public ArrayList<Matricula> getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(ArrayList<Matricula> matriculas) {
        this.matriculas = matriculas;
    }
}
