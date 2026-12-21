package ies.puerto.es.mision3;

import ies.puerto.es.mision1.Motor;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Bateria {
    private final String identificador;
    private final int capacidad;
    private int energia;

    // TODO: Implementar y documentar.
    public Bateria() {
        this.identificador = UUID.randomUUID().toString();
        this.capacidad = 10;
        this.energia = 10;
    }

    // TODO: Implementar y documentar.
    public Bateria(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.capacidad = 10;
    }

    // TODO: Implementar y documentar.
    public Bateria(String identificador, int capacidad, int energia) {
        if (identificador == null || identificador.isBlank()){
            throw new IllegalArgumentException("No peude ser nulo o vacio");
        }
        this.identificador = identificador;
        if (capacidad < 0) {
            throw new IllegalArgumentException();
        }
        this.capacidad = capacidad;
        if (energia < 0) {
            throw new IllegalArgumentException();
        }
        this.energia = energia;
    }

    public String getIdentificador() {
        return identificador;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    // TODO: Implementar y documentar.
    public boolean consumir(int cantidad) {
        if (cantidad < 0) {
            return false;
        }
        energia -= cantidad;
        if (energia < 0) {
            return false;
        }
        return true;
    }

    // TODO: Implementar y documentar.
    public void recargar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if ((energia - cantidad) < 0) {
            energia = 0;
            return;
        }
        energia -= cantidad;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Bateria otroBateria = (Bateria) otro;
        return this.identificador.equals(otroBateria.getIdentificador());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Bateria{" +
                "identificador='" + identificador + '\'' +
                ", capacidad=" + capacidad +
                ", energia=" + energia +
                '}';
    }
}
