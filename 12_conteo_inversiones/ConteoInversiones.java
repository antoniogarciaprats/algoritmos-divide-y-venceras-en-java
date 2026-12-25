/** Algoritmo 12: Conteo de Inversiones en O(n log n) */
public class ConteoInversiones {
    private static long mezclarContar(int[] arr, int[] aux, int izq, int medio, int der) {
        long inv = 0;
        int i = izq, j = medio + 1, k = izq;
        while (i <= medio && j <= der) {
            if (arr[i] <= arr[j]) aux[k++] = arr[i++];
            else { aux[k++] = arr[j++]; inv += (medio - i + 1); }
        }
        while (i <= medio) aux[k++] = arr[i++];
        while (j <= der) aux[k++] = arr[j++];
        System.arraycopy(aux, izq, arr, izq, der - izq + 1);
        return inv;
    }

    public static long contar(int[] arr, int[] aux, int izq, int der) {
        if (izq >= der) return 0;
        int medio = izq + (der - izq) / 2;
        return contar(arr, aux, izq, medio)
             + contar(arr, aux, medio + 1, der)
             + mezclarContar(arr, aux, izq, medio, der);
    }

    public static void main(String[] args) {
        int[] datos = {2, 4, 1, 3, 5};
        long inv = contar(datos, new int[datos.length], 0, datos.length - 1);
        System.out.println("=== 12. Conteo de Inversiones (Java) ===");
        System.out.println("Total inversiones: " + inv);
    }
}
