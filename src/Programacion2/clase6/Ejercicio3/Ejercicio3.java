package Programacion2.clase6.Ejercicio3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Auto> autos = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.println("Ingrese un marca del auto");
            String marca = sc.next();

            System.out.println("Ingrese modelo");
            int modelo = sc.nextInt();

            Auto auto = new Auto(marca,modelo);
            autos.add(auto);
        }

        for(Auto auto : autos){
            System.out.println("Modelo: " + auto.getModelo() + " Marca: " + auto.getMarca());
        }
    }
}
