package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Producto {
    private final String identificador;
    private String nombre;
    private int precio;

    // TODO: Implementar y documentar.
    public Producto() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Poción";
        this.precio = 30;
    }

    // TODO: Implementar y documentar.
    public Producto(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Poción";
        this.precio = 30;
    }

    // TODO: Implementar y documentar.
    public Producto(String identificador, String nombre, int precio) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;

        if (precio <= 0) {
            throw new IllegalArgumentException();
        }
        this.precio = precio;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public String getNombre() {
        return nombre;
    }

    // TODO: Implementar y documentar.
    public int getPrecio() {
        return precio;
    }

    // TODO: Implementar y documentar.
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Producto producto = (Producto) object;
        return Objects.equals(identificador, producto.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }
}