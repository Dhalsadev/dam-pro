package juego.mision04;

import java.time.Duration;
import java.time.LocalDateTime;

public final class Portal {
    private Portal() {
    }

    public static boolean portalCerrado(LocalDateTime llegada, LocalDateTime inicioIncursion) {
        if (llegada == null || inicioIncursion == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser null");
        }

        if (llegada.isAfter(inicioIncursion)) {
            throw new IllegalArgumentException("La llegada es posterior al inicio");
        }

        Duration limite = Duration.ofHours(12);
        Duration tiempoRestante = Duration.between(llegada, inicioIncursion);
        return tiempoRestante.compareTo(limite) < 0;
    }
}
