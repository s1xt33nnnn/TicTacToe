public class Jugador {
    private String name;
    private String simbolo;

    public Jugador(String name, String simbolo) {
        this.name = name;
        this.simbolo = simbolo;
    }

    public String getName() {
        return name;
    }

    public String getSimbolo() {
        return simbolo;
    }

    @Override
    public String toString() {
        return name + " your symbol is " + simbolo;
    }
}
