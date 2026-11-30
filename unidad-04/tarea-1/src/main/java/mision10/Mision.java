package mision10;

import java.util.Objects;

/**
 * Representa una misión del videojuego.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Mision {
    private final String nombre;
    private int recompensa;
    private boolean completada;

    /**
     * Constructor por defecto
     */
    public Mision() {
        this.nombre = "Alpha";
    }


    /**
     * Constructor de la clase
     * @param sNombre
     * @param recompensa
     */
    public Mision(String sNombre, int recompensa) {
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o esta en blanco");
        }
        this.nombre = sNombre.trim();

        if (recompensa <= 0) {
            throw new IllegalArgumentException("recompensa incorrecta");
        }
        this.recompensa = recompensa;
        this.completada = false;
    }

    public String getNombre() {
        return nombre;
    }

    public int getRecompensa() {
        return recompensa;
    }

    public void setRecompensa(int recompensa) {
        this.recompensa = recompensa;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    public int completar() {
        if (isCompletada()) {
            System.out.println("La mision esta completada");
            return 0;
        }
        this.completada = true;
        System.out.println("Recompensa: " +getRecompensa());
        return getRecompensa();
    }

    @Override
    public String toString() {
        return getNombre()+ " | recompensa: " +getRecompensa()+ " | completada: " +isCompletada();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Mision mision = (Mision) object;
        if (!this.nombre.equals(mision.getNombre())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
