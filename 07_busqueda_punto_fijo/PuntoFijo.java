import java.util.Arrays;

/** Algoritmo 07: Búsqueda de Punto Fijo (arr[i] == i) */
public class PuntoFijo {
    public static int buscar(int[] arr, int izq, int der) {
        if (izq > der) return -1;
        int medio = izq + (der - izq) / 2;
        if (arr[medio] == medio) return medio;
        if (arr[medio] < medio) return buscar(arr, medio + 1, der);
        return buscar(arr, izq, medio - 1);
    }

    public static void main(String[] args) {
        int[] datos = {-10, -5, 0, 3, 7, 9, 12};
        int idx = buscar(datos, 0, datos.length - 1);
        System.out.println("=== 07. Busqueda de Punto Fijo (Java) ===");
        System.out.println("Arreglo: " + Arrays.toString(datos));
        System.out.println("Punto fijo encontrado en indice: " + idx);
    }
}
