package mision07;

import java.util.Objects;

/**
 * Representa una armadura del videojuego.
 *
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Armadura {
    private final String nombre;
    private int resistencia;

    /**
     * Constructor por defecto
     */
    public Armadura() {
        this.nombre = "Alpha";
    }

    /**
     * Constructor de la clase
     *
     * @param sNombre String con el nombre de la armadura
     * @param resistencia int que representa la resistencia de la armadura
     */
    public Armadura(String sNombre, int resistencia) {
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o esta en blanco");
        }
        this.nombre = sNombre.trim();

        if (resistencia < 0 || resistencia > 100) {
            throw new IllegalArgumentException("El rango de la resistencia es de 0-100");
        }
        this.resistencia = resistencia;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    public String getNombre() {
        return nombre;
    }

    public int recibirGolpe() {
        this.resistencia = Math.max(0, getResistencia() - 20);
        System.out.println("Resistencia: " + getResistencia());
        return getResistencia();
    }

    @Override
    public String toString() {
        return getNombre() + " | resistencia: " + getResistencia();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Armadura armadura = (Armadura) object;
        if (!this.nombre.equals(armadura.getNombre())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
