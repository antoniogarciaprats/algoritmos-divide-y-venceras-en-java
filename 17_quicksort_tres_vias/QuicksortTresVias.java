import java.util.Arrays;

/** Algoritmo 17: Quicksort de Tres Vías (Bandera Holandesa) */
public class QuicksortTresVias {
    private static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }

    public static void ordenar(int[] a, int bajo, int alto) {
        if (bajo >= alto) return;
        int lt = bajo, gt = alto, i = bajo + 1, pivote = a[bajo];
        while (i <= gt) {
            if (a[i] < pivote) swap(a, lt++, i++);
            else if (a[i] > pivote) swap(a, i, gt--);
            else i++;
        }
        ordenar(a, bajo, lt - 1);
        ordenar(a, gt + 1, alto);
    }

    public static void main(String[] args) {
        int[] datos = {4, 9, 4, 4, 1, 9, 4, 4, 9, 4, 4, 1, 4};
        ordenar(datos, 0, datos.length - 1);
        System.out.println("=== 17. Quicksort 3-Vias (Java) ===");
        System.out.println("Ordenado: " + Arrays.toString(datos));
    }
}
