package juego.mision09;

import java.time.LocalDate;
import java.util.Objects;

public class Aventurero {
    private final String alias;
    private LocalDate fechaIngreso;

    public Aventurero(String alias, LocalDate fechaIngreso) {
        if (alias == null || alias.isBlank()) {
            throw new IllegalArgumentException("El alias no puede ser nulo o vacio");
        }
        if (fechaIngreso == null) {
            throw new IllegalArgumentException("La fecha de ingreso no puede ser nula");
        }
        this.alias = alias;
        this.fechaIngreso = fechaIngreso;
    }

    public LocalDate inicioMesIngreso() {
        return fechaIngreso.withDayOfMonth(1);
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getAlias() {
        return alias;
    }

    @Override
    public String toString() {
        return alias + " | ingreso: " + fechaIngreso;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Aventurero that = (Aventurero) object;
        return Objects.equals(alias, that.alias);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(alias);
    }
}
