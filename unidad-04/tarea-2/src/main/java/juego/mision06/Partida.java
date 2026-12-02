package juego.mision06;

public final class Partida {
    private Partida() {
    }

    public static void main(String[] args) {
        BolsaGemas bolsa = new BolsaGemas("Luna", 10);
        boolean primera = bolsa.guardar(8);
        boolean segunda = bolsa.guardar(3);
        boolean tercera = bolsa.retirar(8);

        System.out.println(primera);
        System.out.println(segunda);
        System.out.println(tercera);
        System.out.println(bolsa);
    }
}
