package Programacion2.clase7;

import java.util.*;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SortedMap<String, Integer> personas = new TreeMap<>();

        while(true){
            System.out.println("Ingrese apellido");
            String nombre = sc.next();

            if ("finalizar".equalsIgnoreCase(nombre)){
                break;
            }

            System.out.println("Ingrese nota");
            Integer nota = sc.nextInt();

            if (personas.containsKey(nombre)){
                System.out.println("Nombre ya registrado");
            } else {
                personas.put(nombre,nota);
            }
        }
        for(Map.Entry<String,Integer> pares : personas.entrySet()){
            System.out.println("Apellido: " + pares.getKey() + " Nota: " + pares.getValue() );
        }
    }
}
