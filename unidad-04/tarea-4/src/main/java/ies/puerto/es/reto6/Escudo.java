package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Escudo {
    private final String identificador;
    private int resistencia;

    // TODO: Implementar y documentar.
    public Escudo() {
        this.identificador = UUID.randomUUID().toString();
        this.resistencia = 50;
    }

    // TODO: Implementar y documentar.
    public Escudo(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.resistencia = 50;
    }

    // TODO: Implementar y documentar.
    public Escudo(String identificador, int resistencia) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        if (resistencia < 0) {
            throw new IllegalArgumentException();
        }
        this.resistencia = resistencia;
    }

    public String getIdentificador() {
        return identificador;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        if (resistencia < 0) {
            throw new IllegalArgumentException();
        }
        this.resistencia = resistencia;
    }

    // TODO: Implementar y documentar.
    public int absorber(int impacto) {
        if (impacto <= 0) {
            throw new IllegalArgumentException("El valor de impacto debe ser positivo");
        }
        if (resistencia >= impacto) {
            resistencia -= impacto;
            return 0;
        }
        impacto -= resistencia;
        resistencia = 0;
        return impacto;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Escudo otroEscudo = (Escudo) otro;
        return this.identificador.equals(otroEscudo.getIdentificador());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Escudo{" +
                "identificador='" + identificador + '\'' +
                ", resistencia=" + resistencia +
                '}';
    }
}
