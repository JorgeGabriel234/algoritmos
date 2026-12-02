package com.isil.pe;

public class RecorridoVector {

    static void recorrer(int[] v,int indice){


        if (indice >= v.length){
            return;
        }

        System.out.println("Elemento es: " + v[indice]);
        recorrer(v, indice + 1);
    }

    public static void main(String[] args){
        int[] vector = {10, 20, 30, 40, 50};
        recorrer(vector, 2);
    }
}
