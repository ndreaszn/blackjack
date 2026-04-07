import java.util.ArrayList;

public class Jugador {

    public String nombre;
    public ArrayList<Carta> mano;
    public boolean plantado;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new ArrayList<>();
        this.plantado = false;
    }

    public void pedirCarta(Carta carta) {
        mano.add(carta);
        System.out.println(nombre + " roba: " + carta);
    }

    public void plantarse() {
        plantado = true;
        System.out.println(nombre + " se planta.");
    }

    public int getPuntuacion() {
        int total = 0;
        int ases = 0;

        for (int i = 0; i < mano.size(); i++) {
            total = total + mano.get(i).getValor();
            if (mano.get(i).valor.equals("A")) {
                ases = ases + 1;
            }
        }

        while (total > 21 && ases > 0) {
            total = total - 10;
            ases = ases - 1;
        }

        return total;
    }

    public void mostrarMano() {
        System.out.print(nombre + " tiene: ");
        for (int i = 0; i < mano.size(); i++) {
            System.out.print(mano.get(i) + "  ");
        }
        System.out.println("(Total: " + getPuntuacion() + ")");
    }
}