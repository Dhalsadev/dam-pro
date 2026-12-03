package juego.mision09;

import java.time.LocalDate;

public final class Partida {
    private Partida() {
    }

    public static void main(String[] args) {
        Aventurero aventurero = new Aventurero("Águila", LocalDate.of(2024, 02, 29));
        System.out.println(Alias.contarVocalesDelAlias(aventurero.getAlias()));
        System.out.println(aventurero.inicioMesIngreso());
    }
}
