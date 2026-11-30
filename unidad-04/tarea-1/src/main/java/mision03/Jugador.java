package mision03;

import java.util.Objects;

/**
 * Representa un jugador del videojuego.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Jugador {
    String nombre;
    int vida;

    /**
     * Constructor por defecto
     */
    public Jugador() {}

    /**
     * Constructor de la clase
     * @param nombre String con el nombre del jugador
     * @throws IllegalArgumentException
     */
    public Jugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o esta en blanco");
        }
        this.nombre = nombre.trim();
        this.vida = 100;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public void recibirDanio(int cantidad) {
        this.vida = getVida() - cantidad;
    }

    public void curar(int cantidad) {
        this.vida = getVida() + cantidad;
    }

    public void mostrarVida() {
        System.out.println("Vida: " +getVida());
    }

    @Override
    public String toString() {
        return getNombre() + " | Vida: " +getVida();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        Jugador jugador = (Jugador) object;
        if (!this.nombre.equals(jugador.getNombre())) {
            return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
