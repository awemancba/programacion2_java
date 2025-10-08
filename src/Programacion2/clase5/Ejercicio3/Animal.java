package Programacion2.clase5.Ejercicio3;

public class Animal {
    private String foto;
    private int tamaño;
    private String localizacion;

    public Animal(String foto, int tamaño, String localizacion) {
        this.foto = foto;
        this.tamaño = tamaño;
        this.localizacion = localizacion;
    }

    public void comer(){
        System.out.println("El animal come..");
    }

    public void dormir(){
        System.out.println("El animal duerme...");
    }

    public void hacerRuido(){
        System.out.println("El animal hace ruido");
    }

    public void caer(){
        System.out.println("El animal se cae");
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public int getTamaño() {
        return tamaño;
    }

    public void setTamaño(int tamaño) {
        this.tamaño = tamaño;
    }

    public String getLocalizacion() {
        return localizacion;
    }

    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    @Override
    public String toString() {
        return "foto: " + foto +
                ", tamaño:" + tamaño +
                ", localizacion:" + localizacion;
    }
}
