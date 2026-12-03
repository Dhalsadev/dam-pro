package juego.mision09;

public final class Alias {
    private Alias() {
    }

    public static int contarVocalesDelAlias(String alias) {
        if (alias == null) {
            throw new IllegalArgumentException("El alias no puede ser nulo");
        }

        String vocales = "aeiouáéíóúü";
        String aliasMinusculas = alias.toLowerCase();
        int cantidad = 0;

        for (int i = 0; i < aliasMinusculas.length(); i++) {
            String letra = String.valueOf(aliasMinusculas.charAt(i));

            if (vocales.contains(letra)) {
                cantidad++;
            }
        }

        return cantidad;
    }

}
