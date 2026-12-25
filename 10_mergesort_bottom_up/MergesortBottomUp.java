import java.util.Arrays;

/** Algoritmo 10: Mergesort Bottom-Up (Iterativo) */
public class MergesortBottomUp {
    private static void mezclar(int[] arr, int[] aux, int izq, int medio, int der) {
        System.arraycopy(arr, izq, aux, izq, der - izq + 1);
        int i = izq, j = medio + 1;
        for (int k = izq; k <= der; k++) {
            if (i > medio) arr[k] = aux[j++];
            else if (j > der) arr[k] = aux[i++];
            else if (aux[i] <= aux[j]) arr[k] = aux[i++];
            else arr[k] = aux[j++];
        }
    }

    public static void ordenar(int[] arr) {
        int n = arr.length;
        int[] aux = new int[n];
        for (int tam = 1; tam < n; tam *= 2) {
            for (int izq = 0; izq < n - tam; izq += 2 * tam) {
                int medio = izq + tam - 1;
                int der = Math.min(izq + 2 * tam - 1, n - 1);
                mezclar(arr, aux, izq, medio, der);
            }
        }
    }

    public static void main(String[] args) {
        int[] datos = {64, 25, 12, 22, 11, 90, 34, 7};
        ordenar(datos);
        System.out.println("=== 10. Mergesort Bottom-Up (Java) ===");
        System.out.println("Ordenado: " + Arrays.toString(datos));
    }
}
