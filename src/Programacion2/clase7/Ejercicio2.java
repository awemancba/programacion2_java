package Programacion2.clase7;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Ejercicio2 {
    public static void main(String[] args) {
        Map<String, int[]> colores = new HashMap<>();
        int[] rojo = {255, 0, 0};
        int[] verde = {0, 255, 0};
        int[] azul = {0, 0, 255};
        int[] turquesa = {64, 224, 208};
        int[] ladrillo = {178, 34, 34};

        colores.put("rojo", rojo);
        colores.put("verde", verde);
        colores.put("azul", azul);
        colores.put("turquesa", turquesa);
        colores.put("ladrillo", ladrillo);

        for (Map.Entry<String, int[]> pares : colores.entrySet()) {
            System.out.println(pares.getKey() + " " + Arrays.toString(pares.getValue()));
        }
    }
}
