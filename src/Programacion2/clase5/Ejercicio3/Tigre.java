package Programacion2.clase5.Ejercicio3;

public class Tigre extends Felino{
    public Tigre(String foto, int tamaño, String localizacion) {
        super(foto, tamaño, localizacion);
    }

    @Override
    public void hacerRuido() {
        System.out.println("grrrrrrr");;
    }

    @Override
    public void comer() {
        System.out.println("El tigre come");;
    }
}
