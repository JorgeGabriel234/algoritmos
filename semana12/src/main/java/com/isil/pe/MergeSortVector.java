package com.isil.pe;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MergeSortVector {
    static void ordenar(int[] vector, int izquierda, int derecha){
        if( izquierda >= derecha) return;
        int medio = izquierda + (derecha - izquierda)/2;
        ordenar(vector, izquierda, medio);
        ordenar(vector, medio +1 , derecha);
        fusionar(vector, izquierda, medio, derecha);
    }

    static void fusionar(int[] vector, int izquierda, int medio, int derecha){
        int n1 = medio - izquierda + 1;
        int n2 = derecha -medio;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for(int i = 0; i <n1; i++){
            L[i] = vector[izquierda + i];
        }
        for(int j = 0; j <n2; j++){
            R[j] = vector[medio + j + 1];
        }
        int i = 0, j = 0, k = izquierda;
        while (i < n1 && j <n2){
            if(L[i] <= R[j]){
                vector[k++] = L[i++];
            }else{
                vector[k++] = R[j++];
            }
        }
        while(i<n1) vector[k++] = L[i++];
        while(j<n2) vector[k++] = R[j++];
    }

    public static void main(String[] args){
        int[] datos = {8,3,5,2,9,1,4,7};
        System.out.println("Antes: " + Arrays.toString(datos));
        ordenar(datos,0, datos.length -1 );
        System.out.println("Despues: " + Arrays.toString(datos));

    }
}
