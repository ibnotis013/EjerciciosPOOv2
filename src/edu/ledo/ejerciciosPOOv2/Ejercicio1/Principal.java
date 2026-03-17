package edu.ledo.ejerciciosPOOv2.Ejercicio1;

import java.util.ArrayList;
import java.util.Arrays;

public class Principal {

    static void main() {
        ArrayList<Integer> listaNiveles = new ArrayList<>(Arrays.asList(10000, 2000, 35000, 4000, 9000));
    mostrarPoderosos(listaNiveles);
    }


    public static void mostrarPoderosos(ArrayList<Integer> lista) {
        for(Integer i : lista) {
            if (i>=9000){
                System.out.println(i);
            }

        }
    }
}




//Objetivo: Recorrer un ArrayList<Integer> con foreach y filtrar datos con if.
//Enunciado: Crea un programa que tenga una lista de niveles de poder de distintos guerreros.
// Crea un método estático llamado mostrarPoderosos que reciba ese ArrayList.
//  El método debe imprimir solo los niveles de poder que sean mayores a 9000.
