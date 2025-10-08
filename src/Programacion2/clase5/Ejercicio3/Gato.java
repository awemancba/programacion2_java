package Programacion2.clase5.Ejercicio3;

public class Gato extends Felino{
    public Gato(String foto, int tamaño, String localizacion) {
        super(foto, tamaño, localizacion);
    }

    public void vacunar(){
        System.out.println("Vacunando el gato");
    }

    @Override
    public void comer() {
        System.out.println("El gato come");;
    }

    @Override
    public void hacerRuido() {
        System.out.println("Miau miauu");;
    }
}
