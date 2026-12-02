package juego.mision08;

import java.util.Objects;

public class CofreJefe {
    private final String runa;
    private int recompensa;
    private boolean abierto;



    public CofreJefe(String runa, int recompensa) {
        if (runa == null || runa.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o esta en blanco");
        }
        this.runa = runa.trim();
        if (recompensa <= 0) {
            throw new IllegalArgumentException("Las monedas no pueden ser negativas");
        }
        this.recompensa = recompensa;
        this.abierto = false;
    }

    public int abrir() {
        if (isAbierto()) {
            System.out.println(0);
            return 0;
        }

        this.abierto = true;
        System.out.println(getRecompensa());
        return getRecompensa();
    }

    public String getRuna() {
        return runa;
    }

    public int getRecompensa() {
        return recompensa;
    }

    public void setRecompensa(int recompensa) {
        this.recompensa = recompensa;
    }

    public boolean isAbierto() {
        return abierto;
    }

    public void setAbierto(boolean abierto) {
        this.abierto = abierto;
    }

    @Override
    public String toString() {
        return getRuna()+ " | recompensa: " +getRecompensa()+ " | abierto: " +isAbierto();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        CofreJefe cofreJefe = (CofreJefe) object;
        return Objects.equals(runa, cofreJefe.runa);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(runa);
    }
}
