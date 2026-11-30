package mision07;

/**
 * Programa de prueba de la misión 7.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Ejercicio7 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {

        System.out.println("Misión 07: proyecto preparado");
        Armadura armadura = new Armadura("Alpha", 80);

        armadura.recibirGolpe();
        armadura.recibirGolpe();
        armadura.recibirGolpe();
        armadura.recibirGolpe();
        armadura.recibirGolpe();

        System.out.println(armadura);
    }
}
