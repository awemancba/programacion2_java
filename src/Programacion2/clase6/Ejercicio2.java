package Programacion2.clase6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;

        List<Integer> numeros = new ArrayList<>();

        while(true){
            System.out.println("Ingrese un numero (0 para finalizar carga)");
            num = sc.nextInt();
            if (num != 0){
                numeros.add(num);
            } else {
                break;
            }
        }

        int suma = 0;
        System.out.println(numeros);
        for (Integer numero : numeros){
            suma += numero;
        }

        double promedio = (double) suma / numeros.size();

        System.out.println(promedio);
    }
}
