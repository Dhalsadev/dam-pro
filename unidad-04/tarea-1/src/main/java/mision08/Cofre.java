package mision08;

import java.util.Objects;

/**
 * Representa un cofre del videojuego.
 *
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Cofre {
    private final String nombre;
    private int monedas;
    private boolean abierto;

    /**
     * Constructor por defecto
     */
    public Cofre() {
        this.nombre = "Alpha";
    }

    /**
     * Constructor de la clase
     * @param sNombre String con el nombre del cofre
     * @param monedas int con las monedas en el cofre
     */
    public Cofre(String sNombre, int monedas) {
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o esta en blanco");
        }
        this.nombre = sNombre.trim();
        if (monedas <= 0) {
            throw new IllegalArgumentException("Las monedas no pueden ser negativas");
        }
        this.monedas = monedas;
        this.abierto = false;
    }

    public String getNombre() {
        return nombre;
    }

    public int getMonedas() {
        return monedas;
    }

    public void setMonedas(int monedas) {
        this.monedas = monedas;
    }

    public boolean isAbierto() {
        return abierto;
    }

    public void setAbierto(boolean abierto) {
        this.abierto = abierto;
    }

    public int abrir() {
        if (isAbierto()) {
            System.out.println("El cofre estaba abierto");
            return 0;
        }

        this.abierto = true;
        System.out.println("Has recibido: " +getMonedas()+ " monedas");
        return getMonedas();
    }

    @Override
    public String toString() {
        return getNombre()+ " | monedas: " +getMonedas()+ " | abierto: " +isAbierto();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Cofre cofre = (Cofre) object;
        if (!this.nombre.equals(cofre.getNombre())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
