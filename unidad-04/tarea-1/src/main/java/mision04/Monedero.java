package mision04;

import java.util.Objects;

/**
 * Representa un monedero del videojuego.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Monedero {
    private String propietario;
    private int monedas;

    /**
     * Constructor por defecto
     */
    public Monedero() {}

    /**
     * Constructor de la clase
     * @param propietario String con el propietario del monedero
     */
    public Monedero(String propietario) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException("El propietario es null o esta en blanco");
        }
        this.propietario = propietario.trim();
        this.monedas = 100;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public int getMonedas() {
        return monedas;
    }

    public void setMonedas(int monedas) {
        this.monedas = monedas;
    }

    public void ganarMonedas(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: La cantidad no puede ser menor o igual a 0");
            return;
        }
        this.monedas = getMonedas() + cantidad;
    }

    public void gastarMonedas(int cantidad) {
        if (cantidad < 0 || cantidad > getMonedas()) {
            System.out.println("Error: La cantidad no puede ser negativa ni superior a las monedas");
            return;
        }
        this.monedas =getMonedas() - cantidad;
    }

    @Override
    public String toString() {
        return getPropietario() + " | Monedas: " + getMonedas();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        Monedero monedero = (Monedero) object;
        if (!this.propietario.equals(monedero.getPropietario())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(propietario);
    }
}
