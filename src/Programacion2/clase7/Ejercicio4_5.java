package Programacion2.clase7;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ejercicio4_5 {
    private static int modificarContra(String usuario, int contra) {
        return contra + (usuario.length() * 5);
    }

    private static String modificarUsuario(String usuario) {
        StringBuilder sb = new StringBuilder();
        for (char letra : usuario.toCharArray()) {
            int nuevoDec = (int) letra + 1;
            sb.append((char) nuevoDec);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> usuarios = new HashMap<>();

        for (int i = 0; i < 3; i++) {
            System.out.println("Ingrese usuario");
            String usuario = sc.next();

            System.out.println("Ingrese contra");
            int contra = sc.nextInt();

            usuarios.put(modificarUsuario(usuario), modificarContra(usuario, contra));
        }

        for (Map.Entry<String, Integer> pares : usuarios.entrySet()) {
            System.out.println("Usuario: " + pares.getKey() + " Contra: " + pares.getValue());
        }
    }
}
