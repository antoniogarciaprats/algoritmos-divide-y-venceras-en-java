/** Algoritmo 24: Fibonacci mediante Exponenciación Rápida de Matrices 2x2 */
public class FibonacciMatrices {
    private static long[][] mult(long[][] A, long[][] B) {
        long[][] C = new long[2][2];
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                for (int k = 0; k < 2; k++)
                    C[i][j] += A[i][k] * B[k][j];
        return C;
    }

    private static long[][] matPow(long[][] base, int n) {
        if (n == 1) return base;
        long[][] mitad = matPow(base, n / 2);
        long[][] res = mult(mitad, mitad);
        if ((n & 1) == 1) res = mult(res, base);
        return res;
    }

    public static long fibonacci(int n) {
        if (n <= 1) return n;
        long[][] Q = {{1, 1}, {1, 0}};
        return matPow(Q, n - 1)[0][0];
    }

    public static void main(String[] args) {
        int n = 45;
        System.out.println("=== 24. Fibonacci por Matrices (Java) ===");
        System.out.println("F(" + n + ") = " + fibonacci(n));
    }
}
