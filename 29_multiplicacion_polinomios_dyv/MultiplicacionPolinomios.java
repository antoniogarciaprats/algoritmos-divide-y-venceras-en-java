import java.util.Arrays;

/** Algoritmo 29: Multiplicación Rápida de Polinomios (Karatsuba Polinomial) */
public class MultiplicacionPolinomios {
    public static int[] multiplicar(int[] A, int[] B) {
        int n = A.length;
        if (n == 1) return new int[]{A[0] * B[0]};
        int k = n / 2;
        int[] A0 = Arrays.copyOfRange(A, 0, k), A1 = Arrays.copyOfRange(A, k, n);
        int[] B0 = Arrays.copyOfRange(B, 0, k), B1 = Arrays.copyOfRange(B, k, n);
        int[] sA = new int[k], sB = new int[k];
        for (int i = 0; i < k; i++) { sA[i] = A0[i] + A1[i]; sB[i] = B0[i] + B1[i]; }
        int[] P1 = multiplicar(A0, B0), P2 = multiplicar(A1, B1), P3 = multiplicar(sA, sB);
        int[] R = new int[2 * n - 1];
        for (int i = 0; i < P1.length; i++) {
            R[i] += P1[i];
            R[i + k] += P3[i] - P1[i] - P2[i];
            R[i + 2 * k] += P2[i];
        }
        return R;
    }

    public static void main(String[] args) {
        int[] A = {1, 2, 3, 4}, B = {5, 6, 7, 8};
        System.out.println("=== 29. Multiplicacion Rapida de Polinomios (Java) ===");
        System.out.println("Coeficientes: " + Arrays.toString(multiplicar(A, B)));
    }
}
