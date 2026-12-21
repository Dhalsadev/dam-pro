package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase kart
 * @author DHalsadev
 * @version 1.0.0
 */
public class Bateria {
    private final String identificador;
    private String nombre;
    private final Motor motor;

    /**
     *
     */
    public Bateria() {
        this.identificador = UUID.randomUUID().toString();
        this.motor = new Motor();
        this.nombre = "Kart básico";
    }

    /**
     *
     * @param identificador
     */
    public Bateria(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.motor = new Motor();
        this.nombre = "Kart básico";
    }

    /**
     *
     * @param identificador
     * @param nombre
     * @param motor
     */
    public Bateria(String identificador, String nombre, Motor motor) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (motor == null) {
            throw new NullPointerException();
        }
        this.motor = motor;
        this.nombre = "Kart básico";
    }

    /**
     *
     * @return
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     *
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @return
     */
    public Motor getMotor() {
        return motor;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    /**
     *
     * @param cantidad
     */
    public void acelerar(int cantidad) {
        motor.acelerar(cantidad);
    }

    /**
     *
     * @param cantidad
     */
    public void frenar(int cantidad) {
        motor.frenar(cantidad);
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Bateria otroKart = (Bateria) otro;
        return this.identificador.equals(otroKart.getIdentificador());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Kart{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", motor=" + motor +
                '}';
    }
}
