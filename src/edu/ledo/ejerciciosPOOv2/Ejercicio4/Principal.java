package edu.ledo.ejerciciosPOOv2.Ejercicio4;

import java.util.ArrayList;
import java.util.Arrays;

public class Principal {
    static void main() {
        ArrayList<String> lista = new ArrayList<>(Arrays.asList("fuego", "agua", "leerMentes", "invisibilidad", "ruben"));

        System.out.println(existeDon(lista,"agua"));

    }

    public static boolean existeDon(ArrayList<String> lista, String don) {
        boolean encontrado = false;
        int i = 0;
        while (i<lista.size()) {
            if (lista.get(i).equalsIgnoreCase(don)) {
                encontrado = true;
                return encontrado;
            }
            else {
                i++;
            }
        }
        return encontrado;

    }


}
/*Objetivo: Uso del bucle while para buscar en un ArrayList<String> y detenerse al encontrarlo.
Enunciado: Tienes una lista de "Dones" (Quirks) registrados.
Crea un método estático existeDon que reciba la lista y el nombre de un Don a buscar.
           Usa un bucle while para recorrer la lista. Si lo encuentra,
            devuelve true inmediatamente. Si llega al final sin encontrarlo, devuelve false.*/