package model;

public class ProfesorSuperClase {
    /**
     * Creamos superclase ya que hay varios datos que t dicen en muchos sitios
     */
    public void mostrar() {
        System.out.println("model.Profesor: " + getNombre() + " - " + getEspecialidad());
    }

    /**
     *
     * @return
     */

    private String getEspecialidad() {
        return "";
    }

    private String getNombre() {
        return "";
    }
}
