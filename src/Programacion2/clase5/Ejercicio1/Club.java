package Programacion2.clase5.Ejercicio1;

public class Club {
    private Socio socio1, socio2, socio3;

    public Club() {
        this.socio1 = new Socio("Franco", 4);
        this.socio2 = new Socio("Franco", 5);
        this.socio3 = new Socio("Franco", 6);
    }

    public void imprimirMayorAntiguedad() {
        if (socio1.getAntiguedad() > socio2.getAntiguedad()
                && socio1.getAntiguedad() > socio3.getAntiguedad() ) {
            System.out.println("El socio " + socio1.getNombre() + "tiene mayor antiguedad");
        } else if(socio2.getAntiguedad() > socio3.getAntiguedad()){
            System.out.println("El socio " + socio2.getNombre() + "tiene mayor antiguedad");
        } else {
            System.out.println("El socio " + socio3.getNombre() + "tiene mayor antiguedad");
        }
    }

}
