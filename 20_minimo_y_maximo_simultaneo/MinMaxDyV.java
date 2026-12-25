/** Algoritmo 20: Mínimo y Máximo Simultáneo */
public class MinMaxDyV {
    static class Par {
        int min, max;
        Par(int min, int max) { this.min = min; this.max = max; }
    }

    public static Par minMax(int[] arr, int izq, int der) {
        if (izq == der) return new Par(arr[izq], arr[izq]);
        if (der == izq + 1) return new Par(Math.min(arr[izq], arr[der]), Math.max(arr[izq], arr[der]));
        int medio = izq + (der - izq) / 2;
        Par a = minMax(arr, izq, medio);
        Par b = minMax(arr, medio + 1, der);
        return new Par(Math.min(a.min, b.min), Math.max(a.max, b.max));
    }

    public static void main(String[] args) {
        int[] datos = {1000, 11, 445, 1, 330, 3000, -5, 78};
        Par r = minMax(datos, 0, datos.length - 1);
        System.out.println("=== 20. Minimo y Maximo Simultaneo (Java) ===");
        System.out.println("Minimo: " + r.min + " | Maximo: " + r.max);
    }
}
