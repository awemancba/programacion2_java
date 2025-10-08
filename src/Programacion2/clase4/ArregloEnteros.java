package Programacion2.clase4;

import java.util.Scanner;

public class ArregloEnteros {
    private Scanner sc;
    private int[] numeros;

    public ArregloEnteros(){
        numeros = new int[4];
    }

    public void cargarArreglo(){
        sc = new Scanner(System.in);
        System.out.println("Cargamos");
        for (int i = 0 ; i < 4;i++){
            System.out.println("Ingrese un entero");
            int numero = sc.nextInt();
            numeros[i] = numero;
        }
    }

    public void mostrarTotal(){
        int suma = 0;
        for(int numero : numeros){
            suma += numero;
        }
        System.out.println("El total es: " + suma);
    }

    public void mostrarMay50(){
        int contador = 0;
        for(int numero : numeros){
            if(numero > 50){
                contador++;
            }
        }
        System.out.println("Cantidad de valores mayor a 50 " + contador);
    }
}
