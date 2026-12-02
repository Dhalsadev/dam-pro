package juego.mision06;

import java.util.Objects;

public class BolsaGemas {
    private final String propietario;
    private int capacidad;
    private int gemas;

    public BolsaGemas(String propietario, int capacidad) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException("El propietario no puede ser nulo o vacio");
        }
        this.propietario = propietario;
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
        this.gemas = 0;
    }

    public boolean guardar(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        int espacioLibre = capacidad - gemas;
        if (cantidad > espacioLibre) {
            return false;
        }
        gemas += cantidad;
        return true;
    }

    public boolean retirar(int cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        if (cantidad > gemas) {
            return false;
        }
        gemas -= cantidad;
        return true;
    }

    public String getPropietario() {
        return propietario;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getGemas() {
        return gemas;
    }

    public void setGemas(int gemas) {
        this.gemas = gemas;
    }

    @Override
    public String toString() {
        return getPropietario() + " | capacidad: " + getCapacidad() + " | gemas: " + getGemas();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        BolsaGemas that = (BolsaGemas) object;
        return Objects.equals(propietario, that.propietario);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(propietario);
    }
}
