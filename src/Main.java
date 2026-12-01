
public class Main {
    public static void main(String[] args) {
        Jugador j = new Jugador("PEPE", 'X');
        System.out.println(j);
        Tabla t = new Tabla();
        t.shoot(1,1,j);
        System.out.println(t);

    }
}
