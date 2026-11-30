package mision01;

/**
 * Programa de prueba de la mision 1.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Ejercicio1 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la linea de comandos
     */
    public static void main(String[] args) {

        Personaje personaje1 = new Personaje("Shadow", 1, 100);
        Personaje personaje2 = new Personaje("Ghost", 3,80);

        System.out.println(personaje1);
        System.out.println(personaje2);

        if (personaje1.equals(personaje2)) {
            System.out.println("Son el mismo personaje");
        } else {
            System.out.println("Son personajes diferentes");
        }
    }
}