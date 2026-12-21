package ies.puerto.es.mision3;

import ies.puerto.es.mision1.Bateria;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Robot {
    private final String identificador;
    private String nombre;
    private int sector;
    private final ies.puerto.es.mision3.Bateria bateria;

    // TODO: Implementar y documentar.
    public Robot() {
        this.identificador = UUID.randomUUID().toString();
        this.bateria = new ies.puerto.es.mision3.Bateria();
        this.nombre = "Robot";
        this.sector = 0;
    }

    // TODO: Implementar y documentar.
    public Robot(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.bateria = new ies.puerto.es.mision3.Bateria();
        this.nombre = "Robot";
    }

    // TODO: Implementar y documentar.
    public Robot(String identificador, String nombre, int sector, ies.puerto.es.mision3.Bateria bateria) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (bateria == null) {
            throw new NullPointerException();
        }
        this.bateria = bateria;
        this.nombre = "Robot";
    }

    public String getIdentificador() {
        return identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
    }

    public int getSector() {
        return sector;
    }

    public void setSector(int sector) {
        this.sector = sector;
    }

    public ies.puerto.es.mision3.Bateria getBateria() {
        return bateria;
    }

    // TODO: Implementar y documentar.
    public boolean mover() {
        if (sector == Integer.MAX_VALUE) {
            return false;
        }
        bateria.consumir(1);
        sector++;
        return true;
    }

    // TODO: Implementar y documentar.
    public void recargar(int cantidad) {
        bateria.recargar(cantidad);
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Robot otroRobot = (Robot) otro;
        return this.identificador.equals(otroRobot.getIdentificador());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Robot{" +
                "identificador='" + identificador + '\'' +
                ", nombre='" + nombre + '\'' +
                ", sector=" + sector +
                ", bateria=" + bateria +
                '}';
    }
}
