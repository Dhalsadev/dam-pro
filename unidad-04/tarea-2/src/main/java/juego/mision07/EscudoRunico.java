package juego.mision07;

import java.util.Objects;

public class EscudoRunico {
    private final String nombre;
    private int energia;

    public EscudoRunico(String nombre, int energia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacio");
        }
        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException("La energia debe estar entre 0 y 100");
        }
        this.nombre = nombre;
        this.energia = energia;
    }

    public boolean bloquear() {
        if (energia < 25) {
            return false;
        }
        energia -= 25;
        return true;
    }

    public int recargar() {
        energia += 40;
        if (energia > 100) {
            energia = 100;
        }
        return energia;
    }

    @Override
    public String toString() {
        return nombre + " | energía: " + energia;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        EscudoRunico that = (EscudoRunico) object;
        return Objects.equals(nombre, that.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
