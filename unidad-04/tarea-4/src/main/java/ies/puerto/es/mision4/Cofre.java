package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Cofre {
    private final String identificador;
    private final Cerradura cerradura;
    private int tesoro;

    // TODO: Implementar y documentar.
    public Cofre() {
        this.identificador = UUID.randomUUID().toString();
        this.cerradura = new Cerradura();
        this.tesoro = 50;
    }

    // TODO: Implementar y documentar.
    public Cofre(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.cerradura = new Cerradura();
        this.tesoro = 50;
    }

    // TODO: Implementar y documentar.
    public Cofre(String identificador, Cerradura cerradura, int tesoro) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        if (cerradura == null) {
            throw new NullPointerException();
        }

        this.cerradura = cerradura;

        if (tesoro < 0) {
            throw new IllegalArgumentException();
        }
        this.tesoro = tesoro;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public Cerradura getCerradura() {
        return cerradura;
    }

    // TODO: Implementar y documentar.
    public int getTesoro() {
        return tesoro;
    }

    // TODO: Implementar y documentar.
    public boolean abrir(String intento) {
        return cerradura.intentarAbrir(intento);
    }

    // TODO: Implementar y documentar.
    public int recoger() {
        int tesoroTemporal = tesoro;
        if (!cerradura.getAbierta()) {
            return 0;
        }
        this.tesoro = 0;
        return tesoroTemporal;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Cofre cofre = (Cofre) object;
        return Objects.equals(identificador, cofre.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Cofre{" +
                "identificador='" + identificador + '\'' +
                ", cerradura=" + cerradura +
                ", tesoro=" + tesoro +
                '}';
    }
}