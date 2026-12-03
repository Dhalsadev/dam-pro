package juego.mision10;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public class InscripcionIncursion {
    private final String codigo;
    private LocalDateTime inicio;
    private boolean retirada;


    public InscripcionIncursion(String codigo, LocalDateTime inicio) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codio no puede ser nulo");
        }
        this.codigo = codigo;
        if (inicio == null) {
            throw new IllegalArgumentException("El inicio no puede ser nulo");
        }
        this.inicio = inicio;
    }

    public String getCodigo() {
        return codigo;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime inicio) {
        if (inicio == null) {
            throw new IllegalArgumentException("El inicio no puede ser nulo");
        }
        if (retirada) {
            throw new IllegalStateException();
        }
        this.inicio = inicio;
    }

    public boolean isRetirada() {
        return retirada;
    }

    public void setRetirada(boolean retirada) {
        this.retirada = retirada;
    }

    public static boolean  puedeRetirarse (LocalDateTime solicitud, LocalDateTime inicio) {
        if (solicitud == null || inicio == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser nulas");
        }
        if (solicitud.isAfter(inicio)) {
            throw new IllegalArgumentException("La solicitud es posterior al inicio");
        }
        Duration limite = Duration.ofHours(24);
        Duration tiempoRestante = Duration.between(solicitud, inicio);
        return tiempoRestante.compareTo(limite) >= 0;
    }

    public boolean retirarse(LocalDateTime solicitud) {
        boolean puedeRetirarse = puedeRetirarse(solicitud, inicio);
        if (retirada) {
            return false;
        }
        if (!puedeRetirarse) {
            return false;
        }
        this.retirada = true;
        return true;
    }

    @Override
    public String toString() {
        return getCodigo() + " | inicio: " + getInicio() + " | retirada: " + isRetirada();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        InscripcionIncursion that = (InscripcionIncursion) o;
        return Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigo);
    }
}
