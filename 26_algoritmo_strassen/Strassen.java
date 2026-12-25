/** Algoritmo 26: Multiplicación Rápida de Matrices (Strassen) */
public class Strassen {
    private static int[][] op(int[][] A, int[][] B, int s) {
        int n = A.length;
        int[][] C = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                C[i][j] = A[i][j] + s * B[i][j];
        return C;
    }

    public static int[][] multiplicar(int[][] A, int[][] B) {
        int n = A.length;
        if (n == 1) return new int[][]{{A[0][0] * B[0][0]}};
        int k = n / 2;
        int[][] A11 = new int[k][k], A12 = new int[k][k], A21 = new int[k][k], A22 = new int[k][k];
        int[][] B11 = new int[k][k], B12 = new int[k][k], B21 = new int[k][k], B22 = new int[k][k];
        for (int i = 0; i < k; i++)
            for (int j = 0; j < k; j++) {
                A11[i][j]=A[i][j];   A12[i][j]=A[i][j+k];
                A21[i][j]=A[i+k][j]; A22[i][j]=A[i+k][j+k];
                B11[i][j]=B[i][j];   B12[i][j]=B[i][j+k];
                B21[i][j]=B[i+k][j]; B22[i][j]=B[i+k][j+k];
            }
        int[][] M1 = multiplicar(op(A11, A22, 1), op(B11, B22, 1));
        int[][] M2 = multiplicar(op(A21, A22, 1), B11);
        int[][] M3 = multiplicar(A11, op(B12, B22, -1));
        int[][] M4 = multiplicar(A22, op(B21, B11, -1));
        int[][] M5 = multiplicar(op(A11, A12, 1), B22);
        int[][] M6 = multiplicar(op(A21, A11, -1), op(B11, B12, 1));
        int[][] M7 = multiplicar(op(A12, A22, -1), op(B21, B22, 1));
        int[][] C = new int[n][n];
        for (int i = 0; i < k; i++)
            for (int j = 0; j < k; j++) {
                C[i][j]     = M1[i][j] + M4[i][j] - M5[i][j] + M7[i][j];
                C[i][j+k]   = M3[i][j] + M5[i][j];
                C[i+k][j]   = M2[i][j] + M4[i][j];
                C[i+k][j+k] = M1[i][j] - M2[i][j] + M3[i][j] + M6[i][j];
            }
        return C;
    }

    public static void main(String[] args) {
        int[][] A = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        int[][] B = {{2,1,1,1},{1,2,1,1},{1,1,2,1},{1,1,1,2}};
        int[][] C = multiplicar(A, B);
        System.out.println("=== 26. Algoritmo de Strassen 4x4 (Java) ===");
        for (int[] fila : C) {
            for (int v : fila) System.out.printf("%4d ", v);
            System.out.println();
        }
    }
}
