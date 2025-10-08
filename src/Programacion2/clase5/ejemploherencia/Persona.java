package Programacion2.clase5.ejemploherencia;

import java.util.Scanner;

public class Persona {
    private Scanner scanner;
    private String nombre;
    private  int edad;

    public Persona() {
        this.scanner = new Scanner(System.in);
    }

    public void cargar(){
        System.out.println("Ingrese nombre: ");
        this.nombre = scanner.next();

        System.out.println("Ingrese edad");
        this.edad = scanner.nextInt();
    }

    public void imprimir(){
        System.out.println("Nombre: " + nombre
        + "Edad: " + edad);
    }

}
