package juego.mision08;

public final class Partida {
    private Partida() {
    }

    public static void main(String[] args) {

        CofreJefe cofre = new CofreJefe("LUX", 75);
        CofreJefe cofre1 = new CofreJefe("LUX", 75);

        cofre.abrir();
        cofre.abrir();
        cofre.abrir();

        System.out.println("Iguales: " + cofre.equals(cofre1));
    }
}
