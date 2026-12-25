/** Algoritmo 27: Subarreglo de Suma Máxima (CLRS Cap. 4) */
public class SubarregloSumaMaxima {
    private static int sumaCruzada(int[] arr, int izq, int medio, int der) {
        int suma = 0, maxIzq = Integer.MIN_VALUE, maxDer = Integer.MIN_VALUE;
        for (int i = medio; i >= izq; i--) { suma += arr[i]; maxIzq = Math.max(maxIzq, suma); }
        suma = 0;
        for (int i = medio + 1; i <= der; i++) { suma += arr[i]; maxDer = Math.max(maxDer, suma); }
        return maxIzq + maxDer;
    }

    public static int maxSubarreglo(int[] arr, int izq, int der) {
        if (izq == der) return arr[izq];
        int medio = izq + (der - izq) / 2;
        return Math.max(
            Math.max(maxSubarreglo(arr, izq, medio), maxSubarreglo(arr, medio + 1, der)),
            sumaCruzada(arr, izq, medio, der)
        );
    }

    public static void main(String[] args) {
        int[] datos = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("=== 27. Subarreglo de Suma Maxima (Java) ===");
        System.out.println("Suma maxima contigua: " + maxSubarreglo(datos, 0, datos.length - 1));
    }
}
