import java.util.Arrays;
import java.util.Random;

/** Algoritmo 15: Quicksort Aleatorizado */
public class QuicksortAleatorizado {
    private static final Random RNG = new Random(42);

    private static void swap(int[] arr, int i, int j) {
        int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
    }

    private static int particion(int[] arr, int bajo, int alto) {
        int idx = bajo + RNG.nextInt(alto - bajo + 1);
        swap(arr, idx, alto);
        int pivote = arr[alto], i = bajo - 1;
        for (int j = bajo; j < alto; j++)
            if (arr[j] <= pivote) swap(arr, ++i, j);
        swap(arr, i + 1, alto);
        return i + 1;
    }

    public static void ordenar(int[] arr, int bajo, int alto) {
        if (bajo < alto) {
            int p = particion(arr, bajo, alto);
            ordenar(arr, bajo, p - 1);
            ordenar(arr, p + 1, alto);
        }
    }

    public static void main(String[] args) {
        int[] datos = {1, 2, 3, 4, 5, 10, 9, 8, 7, 6};
        ordenar(datos, 0, datos.length - 1);
        System.out.println("=== 15. Quicksort Aleatorizado (Java) ===");
        System.out.println("Ordenado: " + Arrays.toString(datos));
    }
}
