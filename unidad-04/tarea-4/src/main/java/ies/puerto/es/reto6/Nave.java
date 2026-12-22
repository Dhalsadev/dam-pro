package ies.puerto.es.reto6;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Nave {
    private final String identificador;
    private int vida;
    private final Arma arma;
    private final Escudo escudo;

    // TODO: Implementar y documentar.
    public Nave() {
        this.identificador = UUID.randomUUID().toString();
        this.arma = new Arma();
        this.escudo = new Escudo();
        this.vida = 100;
    }

    // TODO: Implementar y documentar.
    public Nave(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.arma = new Arma();
        this.escudo = new Escudo();
    }

    // TODO: Implementar y documentar.
    public Nave(String identificador, int vida, Arma arma, Escudo escudo) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        if (arma == null) {
            throw new NullPointerException();
        }
        this.arma = arma;

        if (escudo == null) {
            throw new NullPointerException();
        }
        this.escudo = escudo;

        if(vida < 0 || vida > 100) {
            throw new IllegalArgumentException();
        }
        this.vida = vida;
    }

    public String getIdentificador() {
        return identificador;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public Arma getArma() {
        return arma;
    }

    public Escudo getEscudo() {
        return escudo;
    }

    // TODO: Implementar y documentar.
    public int disparar() {
        if (vida == 0) {
            return 0;
        }
        return arma.disparar();
    }

    // TODO: Implementar y documentar.
    public void recibirImpacto(int impacto) {
        if (impacto <= 0) {
            throw new IllegalArgumentException("El valor de impacto debe ser positivo");
        }
        if (vida == 0) {
            return;
        }
        vida -= escudo.absorber(impacto);
        if (vida < 0) {
            vida = 0;
        }
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Nave otroNave = (Nave) otro;
        return this.identificador.equals(otroNave.getIdentificador());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Nave{" +
                "identificador='" + identificador + '\'' +
                ", vida=" + vida +
                ", arma=" + arma +
                ", escudo=" + escudo +
                '}';
    }
}
