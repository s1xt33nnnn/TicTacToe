public class Tabla {
    public String[][] tablero;
    public int row;
    public int col;

    public Tabla() {
        tablero = new String[3][3];
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[0].length; j++) {
                tablero[i][j] = " · ";
            }
        }
    }

    public boolean shoot(int row, int col, Jugador player) {
        boolean legal = false;
        if (tablero[row - 1][col - 1].equals(" · ")) {
            legal = true;
            tablero[row - 1][col - 1] = " " + player.getSimbolo() + " ";
        }
        return legal;
    }

    public boolean win(Jugador player) {
        for (int i = 0; i < tablero.length; i++) {
            int contador = 0;
            for (int j = 0; j < tablero[0].length; j++) {
                if (tablero[i][j].equals(player.getSimbolo())) {
                    contador++;
                }
            }
            if (contador == 3) {
                return true;
            }
        }
        for (int i = 0; i < tablero[0].length; i++) {
            int contador = 0;
            for (int j = 0; j < tablero.length; j++) {
                if (tablero[i][j].equals(player.getSimbolo())) {
                    contador++;
                }
            }
            if (contador == 3) {
                return true;
            }
        }
        int contador = 0;
        for (int i = 0; i < tablero.length; i++) {
            if (tablero[i][i].equals(player.getSimbolo())){
                contador++;
            }
        }
        if (contador == 3){
            return true;
        }
        contador=0;
        for (int i = 0; i < tablero.length; i++) {

        }
        return win;
    }

    @Override
    public String toString() {
        String s = "   ";
        for (int j = 1; j <= tablero[0].length; j++) {
            s += j + "  ";
        }
        s += "\n";
        for (int i = 0; i < tablero.length; i++) {
            s += (i + 1) + " ";
            for (int j = 0; j < tablero[0].length; j++) {
                s += tablero[i][j];
            }
            s += "\n";
        }
        return s;
    }
}
