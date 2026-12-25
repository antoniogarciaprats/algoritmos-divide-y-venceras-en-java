import java.util.Arrays;

/** Algoritmo 16: Quicksort con Mediana de Tres y Umbral de Recursión */
public class QuicksortMedianaTres {
    private static final int UMBRAL = 6;

    private static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }

    private static void insercion(int[] a, int bajo, int alto) {
        for (int i = bajo + 1; i <= alto; i++) {
            int clave = a[i], j = i - 1;
            while (j >= bajo && a[j] > clave) { a[j + 1] = a[j]; j--; }
            a[j + 1] = clave;
        }
    }

    private static int medianaDeTres(int[] a, int bajo, int alto) {
        int medio = bajo + (alto - bajo) / 2;
        if (a[medio] < a[bajo]) swap(a, bajo, medio);
        if (a[alto] < a[bajo]) swap(a, bajo, alto);
        if (a[alto] < a[medio]) swap(a, medio, alto);
        swap(a, medio, alto - 1);
        return a[alto - 1];
    }

    public static void ordenar(int[] a, int bajo, int alto) {
        if (alto - bajo + 1 <= UMBRAL) { insercion(a, bajo, alto); return; }
        int pivote = medianaDeTres(a, bajo, alto);
        int i = bajo, j = alto - 1;
        while (true) {
            while (a[++i] < pivote) {}
            while (a[--j] > pivote) {}
            if (i < j) swap(a, i, j);
            else break;
        }
        swap(a, i, alto - 1);
        ordenar(a, bajo, i - 1);
        ordenar(a, i + 1, alto);
    }

    public static void main(String[] args) {
        int[] datos = {50, 23, 9, 18, 61, 32, 74, 4, 85, 11, 41, 29};
        ordenar(datos, 0, datos.length - 1);
        System.out.println("=== 16. Quicksort Mediana de Tres + Umbral (Java) ===");
        System.out.println("Ordenado: " + Arrays.toString(datos));
    }
}
