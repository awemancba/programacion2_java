package Programacion2.clase5.Ejercicio3;

import java.util.Arrays;

public class Canino extends Animal {

    public Canino(String foto, int tamaño, String localizacion) {
        super(foto, tamaño, localizacion);
    }

    @Override
    public void hacerRuido() {
        System.out.println("El canino ladra");;
    }

    @Override
    public void caer() {
        System.out.println("El canino se cae");;
    }
}
