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
    }

    // TODO: Implementar y documentar.
    public Cerradura(String identificador, String codigo, boolean abierta) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.codigo = codigo;
        this.abierta = abierta;
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isAbierta() {
        return abierta;
    }

    public void setAbierta(boolean abierta) {
        this.abierta = abierta;
    }

    // TODO: Implementar y documentar.
    public boolean intentarAbrir(String intento) {
        throw new UnsupportedOperationException("TODO");
    }

    // TODO: Implementar y documentar.
    public void cerrar() {
        abierta = false;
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
}
