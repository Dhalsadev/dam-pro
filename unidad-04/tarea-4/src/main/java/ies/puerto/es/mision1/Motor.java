package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase motor de un kart
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Motor {
    private final String identificador;
    private final int velocidadMaxima;
    private int velocidad;

    /**
     * Constructor por defecto de la clase
     */
    public Motor() {
        this.identificador = UUID.randomUUID().toString();
        this.velocidadMaxima = 80;
        this.velocidad = 0;
    }

    /**
     * Constructor de la clase con un identificador
     * @param identificador String valor unico del motor del kart
     */
    public Motor(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.velocidadMaxima = 80;
    }

    /**
     * Constructor de la clase con todos los parametros
     * @param identificador String valor unico del motor
     * @param velocidadMaxima int velocidad maxima del motor
     * @param velocidad velocidad actual del motor
     */
    public Motor(String identificador, int velocidadMaxima, int velocidad) {
        if (identificador == null || identificador.isBlank()){
            throw new IllegalArgumentException("No peude ser nulo o vacio");
        }
        this.identificador = identificador;
        this.velocidadMaxima = velocidadMaxima;
        this.velocidad = velocidad;

    }

    /**
     * Getter del identificador
     * @return String
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Getter velocidad maxima
     * @return int
     */
    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    /**
     * Getter velocidad
     * @return int
     */
    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    /**
     * Funcion que incrementa la velocidad del motor
     * @param cantidad int valor en el que se incrementa la velocidad
     */
    public void acelerar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("El valor es incorrecto");
        }
        velocidad += cantidad;
        if (velocidad > velocidadMaxima) {
            velocidad = velocidadMaxima;
        }
    }

    /**
     * Funcion que reduce la velocidad del motor
     * @param cantidad int valor en el que se reduce la velocidad
     */
    public void frenar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if ((velocidad - cantidad) < 0) {
            velocidad = 0;
            return;
        }
        velocidad -= cantidad;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Motor otroMotor = (Motor) otro;
        return this.identificador.equals(otroMotor.getIdentificador());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Motor{" +
                "identificador='" + identificador + '\'' +
                ", velocidadMaxima=" + velocidadMaxima +
                ", velocidad=" + velocidad +
                '}';
    }
}