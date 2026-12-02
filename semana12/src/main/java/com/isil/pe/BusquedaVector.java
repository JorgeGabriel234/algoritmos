package com.isil.pe;

public class BusquedaVector {

    static int buscar(int[] vector, int clave, int indice){
        if(indice >= vector.length){
            return -1;
        }
        if(vector[indice] == clave){
            return indice;
        }
        return buscar(vector, clave, indice +1);
    }

    public static void main(String[] args){
        int[] vector = {10, 5, 20, 8, 30};
        System.out.println("Encontrado " + buscar(vector,8,0));
        System.out.println("Ausente " + buscar(vector,9,0));

        System.out.println("Encontrado desde posicion 2 " + buscar(vector,8,2));
    }
}
