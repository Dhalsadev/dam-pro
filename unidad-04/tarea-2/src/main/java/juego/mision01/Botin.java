package juego.mision01;

/**
 * Clase que suma los valores del botin que superan el umbral de rareza
 *
 * @author Dhalsadev
 * @version 1.0.0
 */
public final class Botin {

    /**
     * Constructor por defecto de la clase
     */
    private Botin() {
    }

    /**
     * Calcula la suma de los valores que superan el umbral
     *
     * @param valoresBotin int con los valores
     * @param umbralRareza int con el umbral
     * @return long con la suma de los valores que superan el umbral
     */
    public static long sumarBotinDeElite(int[] valoresBotin, int umbralRareza) {
        if (valoresBotin == null) {
            throw new IllegalArgumentException("El array no puede ser nulo");
        }
        if (valoresBotin.length == 0) {
            return 0L;
        }

        long suma = 0L;

        for (int valor:valoresBotin) {

            if (valor > umbralRareza) {
                suma+=valor;
            }
        }

        return suma;

    }

}
