package juego.mision05;

import java.util.Objects;

public class Familiar {
    private final String nombre;
    private String especie;

    public Familiar(String nombre, String especie) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio o nulo");
        }
        this.nombre = nombre;
        if (especie == null || especie.isBlank()) {
            throw new IllegalArgumentException("El especie no puede estar vacio o nulo");
        }
        this.especie = especie;
    }

    public void mostrarFicha() {
        System.out.println(toString());
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return getNombre() + " | especie: " + getEspecie();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Familiar familiar = (Familiar) object;
        return Objects.equals(nombre, familiar.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
