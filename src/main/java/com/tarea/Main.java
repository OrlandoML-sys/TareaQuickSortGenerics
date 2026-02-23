package com.tarea;

public class Main {
    public static void main(String[] args) {
        // 1. Prueba con Enteros
        Integer[] intVector = { 101, 99, 12, 19, 21, 111, 345, 25, 77, 81 };
        Integer[] resultInt = Utils.ordena(intVector);
        System.out.println("Resultado Enteros:");
        Utils.imprimir(resultInt);

        System.out.println("-----------------------------------");

        // 2. Prueba con Floats
        Float[] floatVector = { 19.1f, 456.6f, 23.45f, 12.34f, 11.11f, 354.55f, 78.45f, 28.33f, 45.99f, 108.88f };
        Float[] resultFloat = Utils.ordena(floatVector);
        System.out.println("Resultado Floats:");
        Utils.imprimir(resultFloat);

        // 3. CASO DE FALLO:
        // Al descomentar estas lineas, se detectara como un error ya que String no extiende de Number
        /*
        String[] strVector = {"zz", "aa", "cc", "hh", "bb", "ee", "ll"};
        String[] resultStr = Utils.ordena(strVector);
        */
    }
}