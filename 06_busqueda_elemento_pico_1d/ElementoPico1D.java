import java.util.Arrays;

/** Algoritmo 06: Búsqueda de Elemento Pico en 1D */
public class ElementoPico1D {
    public static int encontrarPico(int[] arr, int izq, int der) {
        int n = arr.length;
        int medio = izq + (der - izq) / 2;
        if ((medio == 0 || arr[medio - 1] <= arr[medio]) &&
            (medio == n - 1 || arr[medio + 1] <= arr[medio])) {
            return medio;
        }
        if (medio > 0 && arr[medio - 1] > arr[medio])
            return encontrarPico(arr, izq, medio - 1);
        return encontrarPico(arr, medio + 1, der);
    }

    public static void main(String[] args) {
        int[] datos = {1, 3, 20, 4, 1, 0, 7, 2};
        int idx = encontrarPico(datos, 0, datos.length - 1);
        System.out.println("=== 06. Elemento Pico 1D (Java) ===");
        System.out.println("Arreglo: " + Arrays.toString(datos));
        System.out.println("Pico encontrado en indice " + idx + " con valor " + datos[idx]);
    }
}
