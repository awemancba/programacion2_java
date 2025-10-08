package Programacion2.clase6.Ejercicio4;


import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Carta> obtenerMazo() {
        List<String> palos = List.of("corazon","trebol","pica","diamante");
        List<Carta> mazo = new ArrayList<>();
        for (String palo : palos){
            for (int i = 1; i < 14; i++) {
                switch (i){
                    case 1 -> mazo.add(new Carta("As",palo));
                    case 11 -> mazo.add(new Carta("J",palo));
                    case 12 -> mazo.add(new Carta("Q",palo));
                    case 13 -> mazo.add(new Carta("K",palo));
                    default -> mazo.add(new Carta(String.valueOf(i),palo));
                }
            }
        }
        return mazo;
    }

    public static void main(String[] args) {
        List<Carta> mazo = obtenerMazo();
        for (Carta carta : mazo){
            System.out.println(carta.getNumero() + " de " + carta.getPalo());
        }
    }
}
