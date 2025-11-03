package com.exercicioextra;
import java.util.Arrays;

public class SelectionSort {
public static String Ordenar_por_SelectionSort() {
        int[] lista = {1,5,7,8,4,0};

        for (int contador = 0; contador < (lista.length - 1); contador ++){
            int index = contador;
            int menorAtual = lista[contador];
            int menorIndex = index;
;
            while (index < lista.length){
                if (lista[index] < menorAtual){
                    menorAtual = lista[index];
                    menorIndex = index;
                }
                index ++;
            }
            int temp = lista[contador];
            lista[contador] = menorAtual;
            lista[menorIndex] = temp;
            System.out.println("Volta: "+contador+" | "+Arrays.toString(lista));
        }
        
        String ResultadoOrdenado = "Lista Ordenada! >_< "+Arrays.toString(lista);
        return (ResultadoOrdenado);
    }
}
