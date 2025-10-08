package Programacion2.clase5.Ejercicio3;

public class Leon extends Felino{
    public Leon(String foto, int tamaño, String localizacion) {
        super(foto, tamaño, localizacion);
    }

    @Override
    public void hacerRuido() {
        System.out.println("graarrrr");;
    }

    @Override
    public void comer() {
        System.out.println("El leon come");;
    }
}
