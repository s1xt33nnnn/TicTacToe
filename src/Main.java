import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean gameover=false;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter name for player X: ");
        String name1 = input.nextLine();
        System.out.println("Enter name for player O: ");
        String name2 = input.nextLine();
        Jugador p1 = new Jugador(name1,"X");
        Jugador p2 = new Jugador(name2,"O");
        Jugador currentPlayer = p1;
        Tabla tabla = new Tabla();
        while(!gameover){
            System.out.println(tabla);
            System.out.println(currentPlayer.getName() + " (" + currentPlayer.getSimbolo() + ") selecciona fila: ");
            int row = input.nextInt();
            System.out.println(currentPlayer.getName() + " (" + currentPlayer.getSimbolo() + ") selecciona columna: ");
            int col = input.nextInt();
            if (tabla.shoot(row,col,currentPlayer)){
                if (currentPlayer == p1){
                    currentPlayer = p2;
                }else {
                    currentPlayer = p1;
                }
            }else {
                System.out.println("Only empty cells. Play again");
            }

        }
    }
}
