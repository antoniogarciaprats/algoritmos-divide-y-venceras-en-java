/** Algoritmo 21: Mediana de Dos Arreglos Ordenados en O(log(min(m, n))) */
public class MedianaDosArreglos {
    public static double mediana(int[] A, int[] B) {
        if (A.length > B.length) return mediana(B, A);
        int m = A.length, n = B.length, izq = 0, der = m;
        while (izq <= der) {
            int i = (izq + der) / 2;
            int j = (m + n + 1) / 2 - i;
            int maxIzqA = (i == 0) ? Integer.MIN_VALUE : A[i - 1];
            int minDerA = (i == m) ? Integer.MAX_VALUE : A[i];
            int maxIzqB = (j == 0) ? Integer.MIN_VALUE : B[j - 1];
            int minDerB = (j == n) ? Integer.MAX_VALUE : B[j];
            if (maxIzqA <= minDerB && maxIzqB <= minDerA) {
                if ((m + n) % 2 == 0)
                    return (Math.max(maxIzqA, maxIzqB) + Math.min(minDerA, minDerB)) / 2.0;
                return Math.max(maxIzqA, maxIzqB);
            } else if (maxIzqA > minDerB) der = i - 1;
            else izq = i + 1;
        }
        return 0.0;
    }

    public static void main(String[] args) {
        int[] A = {1, 3, 8, 9, 15}, B = {7, 11, 18, 19, 21, 25};
        System.out.println("=== 21. Mediana de Dos Arreglos Ordenados (Java) ===");
        System.out.printf("Mediana combinada: %.2f%n", mediana(A, B));
    }
}
