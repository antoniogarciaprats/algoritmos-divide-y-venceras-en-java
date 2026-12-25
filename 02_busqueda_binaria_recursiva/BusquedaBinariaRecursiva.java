import java.util.Arrays;

/**
 * Algoritmo 02: Búsqueda Binaria Recursiva
 */
public class BusquedaBinariaRecursiva {
    public static int buscar(int[] arr, int izq, int der, int objetivo) {
        if (izq > der) return -1;
        int medio = izq + (der - izq) / 2;
        if (arr[medio] == objetivo) return medio;
        if (arr[medio] < objetivo) return buscar(arr, medio + 1, der, objetivo);
        return buscar(arr, izq, medio - 1, objetivo);
    }

    public static void main(String[] args) {
        int[] datos = {5, 12, 19, 27, 34, 48, 63, 77, 91};
        int objetivo = 63;
        int pos = buscar(datos, 0, datos.length - 1, objetivo);
        System.out.println("=== 02. Busqueda Binaria Recursiva (Java) ===");
        System.out.println("Arreglo: " + Arrays.toString(datos));
        System.out.println("Objetivo: " + objetivo + " -> Indice encontrado: " + pos);
    }
}
