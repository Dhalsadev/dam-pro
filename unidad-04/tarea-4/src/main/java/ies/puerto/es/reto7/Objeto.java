package ies.puerto.es.reto7;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Objeto {
    private final String identificador;
    private String nombre;

    // TODO: Implementar y documentar.
    public Objeto() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Gema";
    }

    // TODO: Implementar y documentar.
    public Objeto(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Gema";
    }

    // TODO: Implementar y documentar.
    public Objeto(String identificador, String nombre) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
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
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Objeto objeto = (Objeto) object;
        return Objects.equals(identificador, objeto.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Objeto{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}