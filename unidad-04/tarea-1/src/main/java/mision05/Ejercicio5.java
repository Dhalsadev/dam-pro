package mision05;

/**
 * Programa de prueba de la misión 5.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Ejercicio5 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 05: proyecto preparado");

        PerfilJugador perfilJugador = new PerfilJugador("Shadow");

        perfilJugador.subirNivel();
        perfilJugador.ganarExperiencia(40);
        perfilJugador.ganarExperiencia(60);
        perfilJugador.subirNivel();
        perfilJugador.ganarExperiencia(-10);
        perfilJugador.mostrarPerfil();

        System.out.println(perfilJugador);
    }
}
