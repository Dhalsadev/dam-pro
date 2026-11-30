package mision10;

/**
 * Programa de prueba de la misión 10.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Ejercicio10 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Mision mision = new Mision("Alpha", 100);

        mision.completar();
        mision.completar();
        System.out.println(mision);
    }
}
