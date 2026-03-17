package edu.ledo.ejerciciosPOOv2.Ejercicio6;

import java.util.ArrayList;
import java.util.Arrays;

public class Principal {

    static void main() {
        ArrayList<Integer> lista = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 1, 2, 3, 1, 2, 3));
        System.out.println(contarNochesPeligrosas(lista));

    }

    public static int contarNochesPeligrosas(ArrayList<Integer> lista) {
        int nochesContador = 0;
        for (Integer i : lista) {
            if (i >= 5) {
                nochesContador++;
            }
        }
        return nochesContador;
    }
}
/*Objetivo: Acumular valores de un ArrayList<Integer> basados en una condición múltiple.
Enunciado: Tanjiro anota cuántos demonios derrota cada noche.
Crea el método contarNochesPeligrosas que reciba la lista de Integer.
           El método debe devolver cuántas noches Tanjiro derrotó a más de 5 demonios.*/
