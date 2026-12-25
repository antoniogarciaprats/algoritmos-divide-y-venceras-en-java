/** Algoritmo 34: Recubrimiento de Tablero 2^k x 2^k con Trominós */
public class TrominoTiling {
    private static int idPieza = 0;

    public static void cubrir(int[][] tab, int n, int f, int c, int hf, int hc) {
        if (n == 1) return;
        int t = ++idPieza, m = n / 2;
        if (hf < f + m && hc < c + m) cubrir(tab, m, f, c, hf, hc);
        else { tab[f + m - 1][c + m - 1] = t; cubrir(tab, m, f, c, f + m - 1, c + m - 1); }
        if (hf < f + m && hc >= c + m) cubrir(tab, m, f, c + m, hf, hc);
        else { tab[f + m - 1][c + m] = t; cubrir(tab, m, f, c + m, f + m - 1, c + m); }
        if (hf >= f + m && hc < c + m) cubrir(tab, m, f + m, c, hf, hc);
        else { tab[f + m][c + m - 1] = t; cubrir(tab, m, f + m, c, f + m, c + m - 1); }
        if (hf >= f + m && hc >= c + m) cubrir(tab, m, f + m, c + m, hf, hc);
        else { tab[f + m][c + m] = t; cubrir(tab, m, f + m, c + m, f + m, c + m); }
    }

    public static void main(String[] args) {
        int n = 4;
        int[][] tab = new int[n][n];
        tab[1][2] = -1;
        cubrir(tab, n, 0, 0, 1, 2);
        System.out.println("=== 34. Recubrimiento con Trominos 4x4 (Java) ===");
        for (int[] fila : tab) {
            for (int v : fila) System.out.printf("%3d ", v);
            System.out.println();
        }
    }
}
