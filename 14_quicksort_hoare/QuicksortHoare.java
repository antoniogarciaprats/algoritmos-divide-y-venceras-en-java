import java.util.Arrays;

/** Algoritmo 14: Quicksort con Partición de Hoare */
public class QuicksortHoare {
    private static int particion(int[] arr, int bajo, int alto) {
        int pivote = arr[bajo + (alto - bajo) / 2];
        int i = bajo - 1, j = alto + 1;
        while (true) {
            do { i++; } while (arr[i] < pivote);
            do { j--; } while (arr[j] > pivote);
            if (i >= j) return j;
            int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
        }
    }

    public static void ordenar(int[] arr, int bajo, int alto) {
        if (bajo < alto) {
            int p = particion(arr, bajo, alto);
            ordenar(arr, bajo, p);
            ordenar(arr, p + 1, alto);
        }
    }

    public static void main(String[] args) {
        int[] datos = {29, 10, 14, 37, 13, 2, 18, 25};
        ordenar(datos, 0, datos.length - 1);
        System.out.println("=== 14. Quicksort Hoare (Java) ===");
        System.out.println("Ordenado: " + Arrays.toString(datos));
    }
}
