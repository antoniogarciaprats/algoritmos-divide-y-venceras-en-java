import java.util.Arrays;

/** Algoritmo 04: Límite Superior (Upper Bound) */
public class LimiteSuperior {
    public static int upperBound(int[] arr, int objetivo) {
        int izq = 0, der = arr.length;
        while (izq < der) {
            int medio = izq + (der - izq) / 2;
            if (arr[medio] <= objetivo) izq = medio + 1;
            else der = medio;
        }
        return izq;
    }

    public static void main(String[] args) {
        int[] datos = {2, 4, 4, 4, 7, 9, 12};
        int obj = 4;
        int idx = upperBound(datos, obj);
        System.out.println("=== 04. Limite Superior / Upper Bound (Java) ===");
        System.out.println("Arreglo: " + Arrays.toString(datos));
        System.out.println("Primer indice con valor > " + obj + ": " + idx);
    }
}
