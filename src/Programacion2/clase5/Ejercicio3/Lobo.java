package Programacion2.clase5.Ejercicio3;

public class Lobo extends Canino {
    public Lobo(String foto, int tamaño, String localizacion) {
        super(foto, tamaño, localizacion);
    }

    @Override
    public void hacerRuido() {
        System.out.println("guauuuuuuuuuuuu");;
    }

    @Override
    public void comer() {
        System.out.println("el lobo comeee");;
    }
}
