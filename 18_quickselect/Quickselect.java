import java.util.Random;

/** Algoritmo 18: Quickselect en O(n) esperado */
public class Quickselect {
    private static final Random RNG = new Random(42);
    private static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }

    private static int particion(int[] a, int izq, int der) {
        swap(a, izq + RNG.nextInt(der - izq + 1), der);
        int pivote = a[der], i = izq;
        for (int j = izq; j < der; j++)
            if (a[j] <= pivote) swap(a, i++, j);
        swap(a, i, der);
        return i;
    }

    public static int seleccionar(int[] a, int izq, int der, int k) {
        if (izq == der) return a[izq];
        int p = particion(a, izq, der);
        if (k == p) return a[p];
        if (k < p) return seleccionar(a, izq, p - 1, k);
        return seleccionar(a, p + 1, der, k);
    }

    public static void main(String[] args) {
        int[] datos = {12, 3, 5, 7, 4, 19, 26};
        int k = 3;
        System.out.println("=== 18. Quickselect (Java) ===");
        System.out.println("Elemento k=" + k + " (4to menor): " + seleccionar(datos, 0, datos.length - 1, k));
    }
}
