import java.util.*;

/** Algoritmo 33: Problema del Horizonte Urbano (The Skyline Problem) */
public class SkylineProblem {
    private static void agregar(List<int[]> res, int x, int h) {
        if (!res.isEmpty() && res.get(res.size() - 1)[1] == h) return;
        if (!res.isEmpty() && res.get(res.size() - 1)[0] == x) {
            res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], h);
            return;
        }
        res.add(new int[]{x, h});
    }

    private static List<int[]> mezclar(List<int[]> A, List<int[]> B) {
        List<int[]> res = new ArrayList<>();
        int i = 0, j = 0, h1 = 0, h2 = 0;
        while (i < A.size() && j < B.size()) {
            int x;
            if (A.get(i)[0] < B.get(j)[0]) { x = A.get(i)[0]; h1 = A.get(i++)[1]; }
            else if (B.get(j)[0] < A.get(i)[0]) { x = B.get(j)[0]; h2 = B.get(j++)[1]; }
            else { x = A.get(i)[0]; h1 = A.get(i++)[1]; h2 = B.get(j++)[1]; }
            agregar(res, x, Math.max(h1, h2));
        }
        while (i < A.size()) agregar(res, A.get(i)[0], A.get(i++)[1]);
        while (j < B.size()) agregar(res, B.get(j)[0], B.get(j++)[1]);
        return res;
    }

    public static List<int[]> skyline(int[][] ed, int izq, int der) {
        if (izq == der) {
            List<int[]> r = new ArrayList<>();
            r.add(new int[]{ed[izq][0], ed[izq][2]});
            r.add(new int[]{ed[izq][1], 0});
            return r;
        }
        int mid = izq + (der - izq) / 2;
        return mezclar(skyline(ed, izq, mid), skyline(ed, mid + 1, der));
    }

    public static void main(String[] args) {
        int[][] ed = {{2,9,10}, {3,7,15}, {5,12,12}, {15,20,10}, {19,24,8}};
        List<int[]> h = skyline(ed, 0, ed.length - 1);
        System.out.println("=== 33. Problema del Horizonte / Skyline (Java) ===");
        for (int[] p : h) System.out.print("[" + p[0] + "," + p[1] + "] ");
        System.out.println();
    }
}
