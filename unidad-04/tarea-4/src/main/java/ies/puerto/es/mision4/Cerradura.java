package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Cerradura {
    private final String identificador;
    private final String codigo;
    private boolean abierta;

    // TODO: Implementar y documentar.
    public Cerradura() {
        this.identificador = UUID.randomUUID().toString();
        this.codigo = "0000";
        this.abierta = false;
    }

    // TODO: Implementar y documentar.
    public Cerradura(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.codigo = "0000";
        this.abierta = false;
    }

    // TODO: Implementar y documentar.
    public Cerradura(String identificador, String codigo, boolean abierta) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (codigo.length() != 4) {
            throw new IllegalArgumentException();
        }
        try {
            Integer.valueOf(codigo);
        } catch (Exception e) {
            throw new IllegalArgumentException();
        }

        this.codigo = codigo;

        this.abierta = abierta;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public String getCodigo() {
        return codigo;
    }

    // TODO: Implementar y documentar.
    public boolean getAbierta() {
        return abierta;
    }

    // TODO: Implementar y documentar.
    public boolean intentarAbrir(String intento) {
        if (Objects.equals(intento, codigo)) {
            this.abierta = true;
            return true;
        }
        return getAbierta();
    }

    // TODO: Implementar y documentar.
    public void cerrar() {
        this.abierta = false;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Cerradura cerradura = (Cerradura) object;
        return Objects.equals(identificador, cerradura.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Cerradura{" +
                "identificador='" + identificador + '\'' +
                ", codigo='" + codigo + '\'' +
                ", abierta=" + abierta +
                '}';
    }
}

