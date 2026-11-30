package mision06;

import java.util.Objects;

/**
 * Representa una poción del videojuego.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Pocion {
    private final String nombre;
    private int dosis;

    /**
     * Constructor por defecto
     */
    public Pocion() {
        this.nombre = "test";
    }

    /**
     * Constructor de la clase
     * @param sNombre String con el nombre de la pocion
     * @param dosis int con la dosis de la pocion en enteros
     */
    public Pocion(String sNombre, int dosis) {

        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o esta en blanco");
        }
        this.nombre = sNombre.trim();
        if (dosis < 1 || dosis > 5) {
            throw new IllegalArgumentException("dosis incorrecta");
        }
        this.dosis = dosis;
    }

    public int getDosis() {
        return dosis;
    }

    public void setDosis(int dosis) {
        this.dosis = dosis;
    }

    public String getNombre() {
        return nombre;
    }


    public int beber() {
        if (dosis == 0) {
            return 0;
        }
        this.dosis--;
        return 25;
    }

    @Override
    public String toString() {
        return getNombre() + " | dosis: " + getDosis();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Pocion pocion = (Pocion) object;
        if (!this.nombre.equals(pocion.getNombre())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
