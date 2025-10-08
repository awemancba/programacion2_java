package Programacion2.clase5.Ejercicio3;

public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal("foto animal)", 4, "desierto");
        Felino felino = new Felino("Foto felino", 2, "Selva");
        Canino canino = new Canino("Foto canino", 3, "bosque");
        Gato gato = new Gato("Foto gato",1,"Ciudad");
        Leon leon = new Leon("Foto leon",10,"Amazonas");
        Lobo lobo = new Lobo("Foto lobo",4,"sabana");
        Tigre tigre = new Tigre("foto tigre",7,"zoologico");
        Perro perro = new Perro("foto perro",4,"Casa");

        Animal animal2 = new Animal("foto animal2)", 4, "desierto");
        Felino felino2 = new Felino("Foto felino2", 2, "Selva");
        Canino canino2 = new Canino("Foto canino2", 3, "bosque");
        Gato gato2 = new Gato("Foto gato2",1,"casa");
        Leon leon2 = new Leon("Foto leon2",10,"Amazonas");
        Lobo lobo2 = new Lobo("Foto lobo2",4,"zoologico");
        Tigre tigre2 = new Tigre("foto tigre2",7,"sabana");
        Perro perro2 = new Perro("foto perro2",4,"ciudad");

        System.out.println(animal);
        System.out.println(felino);
        System.out.println(canino);
        System.out.println(gato);
        System.out.println(leon);
        System.out.println(lobo);
        System.out.println(tigre);
        System.out.println(perro);

        System.out.println(animal2);
        System.out.println(felino2);
        System.out.println(canino2);
        System.out.println(gato2);
        System.out.println(leon2);
        System.out.println(lobo2);
        System.out.println(tigre2);
        System.out.println(perro2);



    }


}
