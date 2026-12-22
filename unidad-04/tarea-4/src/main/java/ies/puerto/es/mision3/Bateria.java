package ies.puerto.es.mision3;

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
        this.energia = 10;
    }

    // TODO: Implementar y documentar.
    public Bateria(String identificador, int capacidad, int energia) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (capacidad < 0) {
            throw new IllegalArgumentException();
        }
        this.capacidad = capacidad;
        if (energia < 0 || energia > capacidad) {
            throw new IllegalArgumentException();
        }
        this.energia = energia;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public int getCapacidad() {
        return capacidad;
    }

    // TODO: Implementar y documentar.
    public int getEnergia() {
        return energia;
    }

    // TODO: Implementar y documentar.
    public boolean consumir(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad > energia) {
            return false;
        }
        this.energia = energia - cantidad;
        return true;

    }

    // TODO: Implementar y documentar.
    public void recargar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad + energia > capacidad) {
            this.energia = capacidad;
            return;
        }
        this.energia = cantidad + energia;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Bateria bateria = (Bateria) object;
        return Objects.equals(identificador, bateria.identificador);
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
