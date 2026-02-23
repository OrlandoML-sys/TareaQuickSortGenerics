package com.tarea;

public class Utils {
    /**
     * Este es el metodo generico estatico que sirve para ordenar el vector numerico
     * La restriccion <T extends Number> hace que el codigo solo funciones con datos numericos y no con Strings
     */
    public static <T extends Number> T[] ordena(T[] vector) {
        if (vector == null || vector.length <= 1) {
            return vector;
        }
        quickSort(vector, 0, vector.length - 1);
        return vector;
    }

    private static <T extends Number> void quickSort(T[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static <T extends Number> int partition(T[] arr, int low, int high) {
        // Convertimos a double para poder comparar cualquier tipo numérico (int, float, etc.)
        double pivot = arr[high].doubleValue();
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (arr[j].doubleValue() <= pivot) {
                i++;
                // Intercambio (swap)
                T temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        T temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // Este es el metodo de impresion del arreglo (con posibilidad de ser generico o no)
    public static <T> void imprimir(T[] vector) {
        System.out.print("[ ");
        for (int i = 0; i < vector.length; i++) {
            System.out.print(vector[i] + (i == vector.length - 1 ? "" : ", "));
        }
        System.out.println(" ]");
    }
}