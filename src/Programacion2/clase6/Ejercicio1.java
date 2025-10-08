package Programacion2.clase6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> sistemaSolar = new ArrayList<>();
        for(int i = 0 ; i<8;i++){
            System.out.println("Ingrese nombre del planeta");
            String planeta = sc.next();
            sistemaSolar.add(planeta);
        }

        int cantidadPlanetas = sistemaSolar.size();

        for(int i = 0 ; i < cantidadPlanetas;i++){
            System.out.println(i + " - " + sistemaSolar.get(i));
        }
    }
}
