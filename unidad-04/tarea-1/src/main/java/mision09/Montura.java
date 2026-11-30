package mision09;

import java.util.Objects;

/**
 * Representa una montura del videojuego.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Montura {
    private final String nombre;
    private int energia;

    /**
     * Constructor por defecto
     */
    public Montura() {
        this.nombre = "Alpha";
    }

    /**
     * Constructor de la clase
     * @param sNombre String con el nombre de la montura
     * @param energia int con el nivel de energia de la montura
     */
    public Montura(String sNombre, int energia) {
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o esta en blanco");
        }
        this.nombre = sNombre.trim();

        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException("El rango de la energia es de 0-100");
        }
        this.energia = energia;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public boolean viajar() {
        if (energia < 30) {
            System.out.println("False | Energia: " +getEnergia());
            return false;
        }
        this.energia = getEnergia() - 30;
        System.out.println("True | Energia: " +getEnergia()) ;
        return true;
    }

    @Override
    public String toString() {
        return getNombre()+ " | energia: " +getEnergia();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Montura montura = (Montura) object;
        if (!this.nombre.equals(montura.getNombre())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
