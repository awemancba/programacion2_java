package Programacion2.clase4;

import java.util.Arrays;

public class Ejercicio3_1 {
    public static void main(String[] args) {
        int min = 1;
        int max = 9;
        int sumaInv = 0;
        int sumaDiag = 0;
        int[][] arreglo4x4 = new int[4][4];
        for (int i = 0; i < arreglo4x4.length; i++) {
            for (int j = 0; j < arreglo4x4[i].length; j++) {
                int numero = (int) (Math.random() * (max - min + 1)) + min;
                arreglo4x4[i][j] = numero;
            }
        }


        for (int[] arreglo : arreglo4x4) {
            System.out.println(Arrays.toString(arreglo));
        }


        int j = arreglo4x4.length - 1;
        for (int i = 0; i < arreglo4x4.length; i++) {
            if (j >= 0){
                sumaInv += arreglo4x4[i][j];
            }
            j--;
        }



        System.out.println("La suma de la diagonal invertida es " + sumaInv);

        System.out.println("------------------");

        for (int i = 0; i < arreglo4x4.length; i++) {
            sumaDiag += arreglo4x4[i][i];
        }

        System.out.println("La suma total de la diagonal es " + sumaDiag);


    }
}
