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

    public void shoot(int row, int col, Jugador player) {
        tablero[row - 1][col - 1] = "" + player.getSimbolo();
    }

    public void wins(){

    }

    @Override
    public String toString() {
        String s = "  ";
            for (int j = 1; j <= tablero[0].length; j++) {
                s += j + " ";
            }
            s+= "\n";
        for (int i = 0; i < tablero.length; i++) {
            s += (i + 1) + " ";
            for (int j = 0; j < tablero[0].length; j++) {
                s+= tablero[i][j];
            }
            s += "\n";
        }
        return s;
    }
}
