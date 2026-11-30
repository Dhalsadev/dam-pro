package mision03;

/**
 * Programa de prueba de la misión 3.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Ejercicio3 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {

        System.out.println("Misión 03: proyecto preparado");
        Jugador jugador = new Jugador("Shadow");
        Jugador jugador2 = new Jugador ("Shadow");

        jugador.mostrarVida();
        jugador.recibirDanio(30);
        jugador.mostrarVida();

        jugador.recibirDanio(20);
        jugador.mostrarVida();

        jugador.curar(25);
        jugador.mostrarVida();

        System.out.println(jugador);

        if (jugador.equals(jugador2)) {
            System.out.println("Son el mismo jugador");
        } else {
            System.out.println("Son jugadores diferentes");
        }
    }
}
