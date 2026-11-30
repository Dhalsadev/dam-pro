package mision05;

import java.util.Objects;

/**
 * Representa el perfil de un jugador del videojuego.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class PerfilJugador {
    private String nombre;
    private int nivel;
    private int experiencia;

    /**
     * Constructor por defecto
     */
    public PerfilJugador() {}

    /**
     * Constructor de la clase
     * @param nombre String con el nombre del jugador
     */
    public PerfilJugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o esta en blanco");
        }
        this.nombre = nombre.trim();
        this.nivel = 1;
        this.experiencia = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    public void ganarExperiencia(int cantidad) {
        if (cantidad < 0) {
            System.out.println("Error: La cantidad de experiencia no puede ser negativa");
            return;
        }
        this.experiencia = getExperiencia() + cantidad;
    }

    public void subirNivel() {
        if (getExperiencia() < 100) {
            System.out.println("La experiencia es menor a 100");
            return;
        }
        this.experiencia = getExperiencia() -100;
        this.nivel++;
    }

    public void mostrarPerfil() {
        System.out.println(getNombre() + " | Nivel: " +getNivel() + " | XP: " + getExperiencia());
    }

    @Override
    public String toString() {
        return getNombre() + " | Nivel: " + getNivel() + " | XP: " + getExperiencia();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        PerfilJugador perfilJugador = (PerfilJugador) object;
        if (!this.nombre.equals(perfilJugador.getNombre())) {
            return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
