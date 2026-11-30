package mision02;

import mision01.Personaje;

/**
 * Programa de prueba de la misión 2.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Ejercicio2 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {

        Espada espada1 = new Espada("básica", "Madera", 10);
        Espada espada2 = new Espada("guerrera", "Hierro", 25);
        Espada espada3 = new Espada("legendaria", "diamante", 50);

        espada1.mostrarInformacion();
        espada2.mostrarInformacion();
        espada3.mostrarInformacion();

        System.out.println(espada1);

        if (espada1.equals(espada2)) {
            System.out.println("Son la misma espada");
        } else {
            System.out.println("Son espadas diferentes");
        }
    }
}
