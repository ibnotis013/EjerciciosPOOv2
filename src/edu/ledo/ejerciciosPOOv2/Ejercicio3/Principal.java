package edu.ledo.ejerciciosPOOv2.Ejercicio3;

import java.util.ArrayList;
import java.util.Arrays;

public class Principal {
    static void main() {

        ArrayList<Double> lista = new ArrayList<Double>(Arrays.asList(1.5, 9.2, 14.1, 8.3));
        System.out.println(buscarRecompensaMaxima(lista));
    }
        public static double buscarRecompensaMaxima(ArrayList<Double> lista) {
            double mayor=0.0;
            if(lista.isEmpty()) {
                return 0.0;
            }
            for(Double i : lista) {
                if(i>mayor) {
                    mayor=i;
                }
            }
        return mayor;

        }

}
