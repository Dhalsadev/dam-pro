package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Arma {
    private final String identificador;
    private int danio;
    private int municion;

    // TODO: Implementar y documentar.
    public Arma() {
        this.identificador = UUID.randomUUID().toString();
        this.danio = 20;
        this.municion = 5;
    }

    // TODO: Implementar y documentar.
    public Arma(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
    }

    // TODO: Implementar y documentar.
    public Arma(String identificador, int danio, int municion) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        if (danio <= 0) {
            throw new IllegalArgumentException();
        }
        this.danio = danio;

        if (municion < 0) {
            throw new IllegalArgumentException();
        }
        this.municion = municion;
    }

    public String getIdentificador() {
        return identificador;
    }

    public int getDanio() {
        return danio;
    }

    public void setDanio(int danio) {
        if (danio <= 0) {
            throw new IllegalArgumentException();
        }
        this.danio = danio;
    }

    public int getMunicion() {
        return municion;
    }

    public void setMunicion(int municion) {
        this.municion = municion;
    }

    // TODO: Implementar y documentar.
    public int disparar() {
        if (municion == 0) {
            return 0;
        }
        municion--;
        return danio;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Arma arma = (Arma) object;
        return Objects.equals(identificador, arma.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Arma{" +
                "identificador='" + identificador + '\'' +
                ", danio=" + danio +
                ", municion=" + municion +
                '}';
    }
}
