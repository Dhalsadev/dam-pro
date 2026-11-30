package mision08;

/**
 * Programa de prueba de la misión 8.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Ejercicio8 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {

        Cofre cofre = new Cofre("Alpha", 50);

        cofre.abrir();
        cofre.abrir();

        System.out.println(cofre);
    }
}
