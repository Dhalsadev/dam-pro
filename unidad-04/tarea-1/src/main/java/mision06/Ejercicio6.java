package mision06;

/**
 * Programa de prueba de la misión 6.
 *
 * @author Alumno
 * @version 1.0
 */
public class Ejercicio6 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 06: proyecto preparado");
        Pocion pocion = new Pocion("Alpha", 3);
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion.beber());
        System.out.println(pocion);
    }
}
