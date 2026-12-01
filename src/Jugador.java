public class Jugador {
    private String name;
    private char simbolo;

    public Jugador(String name, char simbolo) {
        this.name = name;
        this.simbolo = simbolo;
    }

    public String getName() {
        return name;
    }

    public char getSimbolo() {
        return simbolo;
    }

    @Override
    public String toString() {
        return name + " your symbol is " + simbolo;
    }
}
