package juego.mision10;

import java.time.LocalDateTime;

public final class Partida {
    private Partida() {
    }

    public static void main(String[] args) {
        LocalDateTime inicio = LocalDateTime.of(2026, 7, 2, 20, 0);
        InscripcionIncursion plaza = new InscripcionIncursion("1", inicio);

        System.out.println(plaza.retirarse(inicio.minusHours(23)));
        System.out.println(plaza.retirarse(inicio.minusHours(24)));
        System.out.println(plaza.retirarse(inicio.minusHours(24)));
    }
}
