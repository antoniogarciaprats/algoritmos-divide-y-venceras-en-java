import java.util.Arrays;

/** Algoritmo 03: Límite Inferior (Lower Bound) */
public class LimiteInferior {
    public static int lowerBound(int[] arr, int objetivo) {
        int izq = 0, der = arr.length;
        while (izq < der) {
            int medio = izq + (der - izq) / 2;
            if (arr[medio] < objetivo) izq = medio + 1;
            else der = medio;
        }
        return izq;
    }

    public static void main(String[] args) {
        int[] datos = {2, 4, 4, 4, 7, 9, 12};
        int obj = 4;
        int idx = lowerBound(datos, obj);
        System.out.println("=== 03. Limite Inferior / Lower Bound (Java) ===");
        System.out.println("Arreglo: " + Arrays.toString(datos));
        System.out.println("Primer indice con valor >= " + obj + ": " + idx);
    }
}
