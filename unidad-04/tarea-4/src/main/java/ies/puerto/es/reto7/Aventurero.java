package ies.puerto.es.reto7;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Aventurero {
    private final String identificador;
    private Inventario inventario;

    // TODO: Implementar y documentar.
    public Aventurero() {
        this.identificador = UUID.randomUUID().toString();
        this.inventario = new Inventario();
    }

    // TODO: Implementar y documentar.
    public Aventurero(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.inventario = new Inventario();
    }

    // TODO: Implementar y documentar.
    public Aventurero(String identificador, Inventario inventario) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (inventario == null) {
            throw new NullPointerException();
        }
        this.inventario = inventario;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public Inventario getInventario() {
        return inventario;
    }

    // TODO: Implementar y documentar.
    public boolean recoger(Objeto objeto) {
        inventario.agregar(objeto);
        return true;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Aventurero that = (Aventurero) object;
        return Objects.equals(identificador, that.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Aventurero{" +
                "identificador='" + identificador + '\'' +
                ", inventario=" + inventario +
                '}';
    }
}
