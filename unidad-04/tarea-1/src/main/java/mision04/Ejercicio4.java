package mision04;

/**
 * Programa de prueba de la misión 4.
 * @author Dhalsadev
 * @version 1.0.0
 */
public class Ejercicio4 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Monedero monedero = new Monedero("Shadow");
        Monedero monedero2 = new Monedero("Manolito");

        monedero.ganarMonedas(50);
        monedero.gastarMonedas(80);
        monedero.gastarMonedas(200);
        monedero.ganarMonedas(-50);

        System.out.println(monedero);

        if (monedero.equals(monedero2)) {
            System.out.println("Son el mismo monedero");
        } else {
            System.out.println("Son monederos diferentes");
        }
    }
}
