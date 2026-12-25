import java.util.Arrays;

/** Algoritmo 11: Mergesort Híbrido con Umbral de Recursión */
public class MergesortHibrido {
    private static final int UMBRAL = 8;

    private static void insercion(int[] arr, int izq, int der) {
        for (int i = izq + 1; i <= der; i++) {
            int clave = arr[i], j = i - 1;
            while (j >= izq && arr[j] > clave) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = clave;
        }
    }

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

    public static void ordenar(int[] arr, int[] aux, int izq, int der) {
        if (der - izq + 1 <= UMBRAL) {
            insercion(arr, izq, der);
            return;
        }
        int medio = izq + (der - izq) / 2;
        ordenar(arr, aux, izq, medio);
        ordenar(arr, aux, medio + 1, der);
        if (arr[medio] <= arr[medio + 1]) return;
        mezclar(arr, aux, izq, medio, der);
    }

    public static void main(String[] args) {
        int[] datos = {45, 12, 88, 3, 29, 17, 64, 5, 91, 22, 14, 77, 8, 53, 31, 2};
        ordenar(datos, new int[datos.length], 0, datos.length - 1);
        System.out.println("=== 11. Mergesort Hibrido (Java) ===");
        System.out.println("Ordenado: " + Arrays.toString(datos));
    }
}
