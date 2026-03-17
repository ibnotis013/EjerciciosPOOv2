package edu.ledo.ejerciciosPOOv2.Ejercicio5;

import java.util.ArrayList;
import java.util.Arrays;

public class Principal {

    static void main() {
        ArrayList<Double> lista = new ArrayList<>(Arrays.asList(2.4, 9.2, 0.0, 5.6, 0.0, 7.5));
        System.out.println(calcularPromedioValido(lista));
    }

    public static double calcularPromedioValido(ArrayList<Double> lista) {
        double acumuladorNotas = 0;
        int divisorNotas = 0;
        for (Double d : lista) {
            if (d != 0.0) {
                acumuladorNotas += d;
                divisorNotas++;
            }
        }
        return acumuladorNotas / divisorNotas;
    }

}
/*Objetivo: Calcular un promedio en un ArrayList<Double>, saltando los ceros con if-else.
Enunciado: Ibiki Morino está evaluando el examen escrito. Tienes un ArrayList<Double> con las notas.
Algunos ninjas hicieron trampa y tienen un 0.0 automático. Crea un método calcularPromedioValido
                                                                                                                                                                           que sume las notas y calcule la media, pero ignorando los ceros en el conteo total.*/