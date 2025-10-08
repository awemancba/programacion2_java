package Programacion2.clase5.Ejercicio3;

public class Felino extends Animal{

    public Felino(String foto, int tamaño, String localizacion) {
        super(foto, tamaño, localizacion);
    }

    @Override
    public void hacerRuido(){
        System.out.println("El felino maulla");
    }
    @Override
    public void caer(){
        System.out.println("El felino se cae");
    }
}
