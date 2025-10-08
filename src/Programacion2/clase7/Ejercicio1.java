package Programacion2.clase7;

import java.util.HashMap;
import java.util.Map;

public class Ejercicio1 {
    public static void main(String[] args) {
        Map<String,String> paises = new HashMap<>();
        paises.put("Argentina", "Cordoba");
        paises.put("España", "Madrid");
        paises.put("Brasil","Brasilia");
        paises.put("EEUU", "Washington DC");
        paises.put("Chile", "Santiago de Chile");

        for (Map.Entry<String, String> pares : paises.entrySet()){
            System.out.println("Pais: " + pares.getKey() + " Capital: " + pares.getValue());
        }
    }
}
