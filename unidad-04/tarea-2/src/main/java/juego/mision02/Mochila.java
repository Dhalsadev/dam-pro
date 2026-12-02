package juego.mision02;

/**
 * Clase que mueve las maldiciones al fondo de la mochila
 *
 * @author Dhalsadev
 * @version 1.0.0
 */
public final class Mochila {

    /**
     * Constructor por defecto de la clase
     */
    private Mochila() {
    }

    /**
     * Coloca los numeros negativos a la derecha
     *
     * @param mochila array de enteros con los numeros
     * @return array con los numeros negativos a la derecha
     */
    public static int[] moverMaldicionesAlFondo(int[] mochila) {

        if (mochila == null) {
            throw new IllegalArgumentException("El array no puede ser nulo");
        }

        int[] resultado = new int[mochila.length];
        int posicion = 0;

        for (int i = 0; i < mochila.length; i++) {
            int valor = mochila[i];
            if (valor >= 0) {
                resultado[posicion] = valor;
                posicion++;
            }
        }
        for (int i = 0; i < mochila.length || posicion < mochila.length; i++) {
            int valor = mochila[i];
            if (valor < 0) {
                resultado[posicion] = valor;
                posicion++;
            }
        }
        return resultado;
    }

}
