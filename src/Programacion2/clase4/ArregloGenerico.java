package Programacion2.clase4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArregloGenerico <T>{
    private Scanner scanner;
    private List<T> arreglo;

    public ArregloGenerico(){
        arreglo = new ArrayList<>(4);
    }

}
