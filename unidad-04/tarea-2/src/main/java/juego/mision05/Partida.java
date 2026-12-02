package juego.mision05;

public final class Partida {
    private Partida() {

    }

    public static void main(String[] args) {
        Familiar Luna = new Familiar("Luna", "cuervo");

        Luna.mostrarFicha();
        System.out.println("Iguales: " + Luna.equals(Luna));
    }
}
