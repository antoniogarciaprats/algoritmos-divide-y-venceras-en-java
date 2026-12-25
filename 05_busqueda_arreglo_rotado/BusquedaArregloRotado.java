import java.util.Arrays;

/** Algoritmo 05: Búsqueda en Arreglo Ordenado y Rotado */
public class BusquedaArregloRotado {
    public static int buscar(int[] arr, int objetivo) {
        int izq = 0, der = arr.length - 1;
        while (izq <= der) {
            int medio = izq + (der - izq) / 2;
            if (arr[medio] == objetivo) return medio;
            if (arr[izq] <= arr[medio]) {
                if (objetivo >= arr[izq] && objetivo < arr[medio]) der = medio - 1;
                else izq = medio + 1;
            } else {
                if (objetivo > arr[medio] && objetivo <= arr[der]) izq = medio + 1;
                else der = medio - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] datos = {15, 18, 22, 30, 2, 5, 8, 11};
        int obj = 5;
        System.out.println("=== 05. Busqueda en Arreglo Rotado (Java) ===");
        System.out.println("Arreglo: " + Arrays.toString(datos));
        System.out.println("Objetivo: " + obj + " -> Indice: " + buscar(datos, obj));
    }
}
