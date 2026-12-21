package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Guerrero {
    private final String identificador;
    private String nombre;
    private final Arma arma;

    // TODO: Implementar y documentar.
    public Guerrero() {
        this.identificador = UUID.randomUUID().toString();
        this.arma = new Arma();
        this.nombre = "Guerrero";
    }

    // TODO: Implementar y documentar.
    public Guerrero(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.arma = new Arma();
        this.nombre = "Guerro";
    }

    // TODO: Implementar y documentar.
    public Guerrero(String identificador, String nombre, Arma arma) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (arma == null) {
            throw new NullPointerException();
        }
        this.arma = arma;
        this.nombre = "Guerrero";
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

    public Arma getArma() {
        return arma;
    }

    // TODO: Implementar y documentar.
    public int atacar() {
        return arma.atacar();
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Guerrero otroGuerrero = (Guerrero) otro;
        return this.identificador.equals(otroGuerrero.getIdentificador());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Guerrero{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", arma=" + arma +
                '}';
    }
}
