import java.util.Arrays;

/** Algoritmo 09: Mergesort Clásico (Top-Down) */
public class MergesortClasico {
    private static void mezclar(int[] arr, int izq, int medio, int der) {
        int[] L = Arrays.copyOfRange(arr, izq, medio + 1);
        int[] R = Arrays.copyOfRange(arr, medio + 1, der + 1);
        int i = 0, j = 0, k = izq;
        while (i < L.length && j < R.length) {
            arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        }
        while (i < L.length) arr[k++] = L[i++];
        while (j < R.length) arr[k++] = R[j++];
    }

    public static void ordenar(int[] arr, int izq, int der) {
        if (izq < der) {
            int medio = izq + (der - izq) / 2;
            ordenar(arr, izq, medio);
            ordenar(arr, medio + 1, der);
            mezclar(arr, izq, medio, der);
        }
    }

    public static void main(String[] args) {
        int[] datos = {38, 27, 43, 3, 9, 82, 10};
        ordenar(datos, 0, datos.length - 1);
        System.out.println("=== 09. Mergesort Clasico (Java) ===");
        System.out.println("Ordenado: " + Arrays.toString(datos));
    }
}
