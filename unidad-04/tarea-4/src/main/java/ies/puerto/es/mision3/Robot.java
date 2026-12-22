package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Robot {
    private final String identificador;
    private String nombre;
    private int sector;
    private final Bateria bateria;

    // TODO: Implementar y documentar.
    public Robot() {
        this.identificador = UUID.randomUUID().toString();
        this.nombre = "Robot";
        this.sector = 0;
        this.bateria = new Bateria();
    }

    // TODO: Implementar y documentar.
    public Robot(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.nombre = "Robot";
        this.sector = 0;
        this.bateria = new Bateria();
    }

    // TODO: Implementar y documentar.
    public Robot(String identificador, String nombre, int sector, Bateria bateria) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre;
        if (sector < 0) {
            throw new IllegalArgumentException();
        }
        this.sector = sector;
        if (bateria == null) {
            throw new NullPointerException();
        }
        this.bateria = bateria;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public String getNombre() {
        return nombre;
    }

    // TODO: Implementar y documentar.
    public int getSector() {
        return sector;
    }

    // TODO: Implementar y documentar.
    public Bateria getBateria() {
        return bateria;
    }

    // TODO: Implementar y documentar.
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    // TODO: Implementar y documentar.
    public boolean mover() {
        if (sector == Integer.MAX_VALUE) {
            return false;
        }
        if (bateria.getEnergia() == 0) {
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
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Robot robot = (Robot) object;
        return Objects.equals(identificador, robot.identificador);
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