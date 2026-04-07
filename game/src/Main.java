import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // crear card deck
        ArrayList<Carta> baraja = new ArrayList<>();
        String[] palos   = {"Corazones", "Diamantes", "Treboles", "Picas"};
        String[] valores = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};

        for (int i = 0; i < palos.length; i++) {
            for (int j = 0; j < valores.length; j++) {
                baraja.add(new Carta(valores[j], palos[i]));
            }
        }

        // mezclar la baraja [figure out how]





        System.out.print("¿Cómo te llamas? ");
        String nombre = sc.nextLine();

        Jugador jugador = new Jugador(nombre);
        Jugador ia = new Jugador("IA");

        // repartir 2 cartas iniciales








        // scoreboard
        System.out.println("\n===== RESULTADO =====");
        jugador.mostrarMano();
        ia.mostrarMano();

        int pJugador = jugador.getPuntuacion();
        int pIA = ia.getPuntuacion();

        if (pJugador > 21) {
            System.out.println("Has perdido. Te pasaste de 21.");
        } else if (pIA > 21) {
            System.out.println("Has ganado! La IA se pasó de 21.");
        } else if (pJugador > pIA) {
            System.out.println("Has ganado! " + pJugador + " vs " + pIA);
        } else if (pIA > pJugador) {
            System.out.println("Has perdido. " + pJugador + " vs " + pIA);
        } else {
            System.out.println("Empate. " + pJugador + " vs " + pIA);
        }
    }
}