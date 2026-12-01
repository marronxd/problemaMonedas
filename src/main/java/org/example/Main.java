package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        ArrayList<Integer> C1 = new ArrayList<>(Arrays.asList(1, 5, 10, 20));
        ArrayList<Integer> C2 = new ArrayList<>(Arrays.asList(1, 3, 4));
        ArrayList<Integer> C3 = new ArrayList<>(Arrays.asList(2, 5));

        System.out.println(minMonedas_fuerza_bruta(C1, 5)); // 5  (20+10+5+1)... = 4
        System.out.println(minMonedas_fuerza_bruta(C2, 6));  // 2  (3+3)
        System.out.println(minMonedas_fuerza_bruta(C3, 3));  // -1
    }


    public static int minMonedas_fuerza_bruta(ArrayList<Integer> arreglo, int monto) {
        int resultado = buscar(arreglo, monto);
        return (resultado == Integer.MAX_VALUE) ? -1 : resultado;
    }

    private static int buscar(ArrayList<Integer> arreglo, int monto) {

        // Caso base: monto exacto, no hacen falta más monedas
        if (monto == 0) {
            return 0;
        }

        // Caso base: nos pasamos, este camino es imposible
        if (monto < 0) {
            return Integer.MAX_VALUE;
        }

        int monedasMinimas = Integer.MAX_VALUE;

        for (int moneda : arreglo) {
            int resultado = buscar(arreglo, monto - moneda);

            // Solo cuenta si ese camino sí llegó a una solución
            if (resultado != Integer.MAX_VALUE) {
                monedasMinimas = Math.min(monedasMinimas, resultado + 1);
            }
        }
        return monedasMinimas;
    }



    // apliccando top - down porque es recursivo
    public static int minMonedas_dinamica_topdown(ArrayList<Integer> arreglo, int monto){

        if(arreglo.contains(monto)){
            return 1;
        }

        int resultado = auxiliar_topdown(arreglo, monto, new ArrayList<Integer>());
        return (resultado == Integer.MAX_VALUE) ? -1 : resultado;
    }

    public static int auxiliar_topdown(ArrayList<Integer> arreglo, int monto, ArrayList<Integer> memoria) {

        if(monto == 0){
            return 0;
        }
        if(monto < 0){
            return Integer.MAX_VALUE;
        }

        int minimo_monedas = Integer.MAX_VALUE;

        for(int moneda : arreglo){

            int resultado = auxiliar_topdown(arreglo, monto - moneda, memoria);

            if(resultado != Integer.MAX_VALUE){
                minimo_monedas = Math.min(minimo_monedas, resultado + 1);
            }
        }
        memoria.add(monto, minimo_monedas);

        return minimo_monedas;
    }
}
