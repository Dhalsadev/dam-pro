package ies.puerto.es.reto5;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Monedero {
    private final String identificador;
    private int saldo;

    // TODO: Implementar y documentar.
    public Monedero() {
        this.identificador = UUID.randomUUID().toString();
        this.saldo = 100;
    }

    // TODO: Implementar y documentar.
    public Monedero(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.saldo = 100;
    }

    // TODO: Implementar y documentar.
    public Monedero(String identificador, int saldo) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.saldo = saldo;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public int getSaldo() {
        return saldo;
    }

    // TODO: Implementar y documentar.
    public boolean gastar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad > saldo) {
            return false;
        }
        this.saldo = saldo - cantidad;
        return true;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Monedero monedero = (Monedero) object;
        return Objects.equals(identificador, monedero.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Monedero{" +
                "identificador='" + identificador + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}