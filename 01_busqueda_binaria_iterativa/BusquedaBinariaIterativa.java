import java.util.Arrays;

/**
 * Algoritmo 01: Búsqueda Binaria Iterativa
 * Complejidad Temporal: O(log n) | Complejidad Espacial: O(1)
 */
public class BusquedaBinariaIterativa {
    public static int buscar(int[] arr, int objetivo) {
        int izq = 0, der = arr.length - 1;
        while (izq <= der) {
            int medio = izq + (der - izq) / 2;
            if (arr[medio] == objetivo) return medio;
            if (arr[medio] < objetivo) izq = medio + 1;
            else der = medio - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] datos = {3, 8, 15, 23, 42, 56, 71, 89, 95};
        int objetivo = 42;
        int pos = buscar(datos, objetivo);
        System.out.println("=== 01. Busqueda Binaria Iterativa (Java) ===");
        System.out.println("Arreglo: " + Arrays.toString(datos));
        System.out.println("Objetivo: " + objetivo + " -> Indice encontrado: " + pos);
    }
}
