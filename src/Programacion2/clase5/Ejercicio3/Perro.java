package Programacion2.clase5.Ejercicio3;

public class Perro extends Canino{
    public Perro(String foto, int tamaño, String localizacion) {
        super(foto, tamaño, localizacion);
    }

    public void vacunar(){
        System.out.println("El perro se vacuna");
    }

    public void sacarPasear(){
        System.out.println("El perro esta paseando");
    }
}
