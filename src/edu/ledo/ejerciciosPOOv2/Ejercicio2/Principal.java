package edu.ledo.ejerciciosPOOv2.Ejercicio2;

import java.util.ArrayList;
import java.util.Arrays;

public class Principal {
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>(Arrays.asList("pikachu", "raichu", "raycuaza", "ipi"));

        contarPorLetras(lista, 'r');

    }

    public static void contarPorLetras(ArrayList<String> lista, char letra) {
        String letraEnString = String.valueOf(letra);
        int pokemons = 0;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).startsWith(letraEnString)) {
                pokemons++;
            }
        }
        System.out.println(pokemons);
    }
}
