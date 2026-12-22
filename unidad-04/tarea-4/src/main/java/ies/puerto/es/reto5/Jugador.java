package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Jugador {
    private final String identificador;
    private String nombre;
    private final Monedero monedero;

    // TODO: Implementar y documentar.
    public Jugador() {
        this.identificador = UUID.randomUUID().toString();
        this.monedero = new Monedero();
        this.nombre = "Jugador";
    }

    // TODO: Implementar y documentar.
    public Jugador(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Jugador";
        this.monedero = new Monedero();
    }

    // TODO: Implementar y documentar.
    public Jugador(String identificador, String nombre, Monedero monedero) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;

        if (monedero == null) {
            throw new NullPointerException();
        }
        this.monedero = monedero;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    public Monedero getMonedero() {
        return monedero;
    }

    // TODO: Implementar y documentar.
    public boolean comprar(Producto producto) {
        if (producto == null) {
            throw new NullPointerException();
        }
        return monedero.gastar(producto.getPrecio());
    }

    // TODO: Implementar y documentar.
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Jugador otroJugador = (Jugador) otro;
        return this.identificador.equals(otroJugador.getIdentificador());
    }

    // TODO: Implementar y documentar.
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    // TODO: Implementar y documentar.
    public String toString() {
        return "Jugador{" +
                "identificador='" + identificador + '\'' +
                ", nombre=" + nombre +
                ", monedero=" + monedero +
                '}';
    }
}
