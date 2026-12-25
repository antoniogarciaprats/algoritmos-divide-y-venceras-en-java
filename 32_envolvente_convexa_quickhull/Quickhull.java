import java.util.*;

/** Algoritmo 32: Envolvente Convexa por Divide y Vencerás (Quickhull) */
public class Quickhull {
    static class Punto {
        int x, y;
        Punto(int x, int y) { this.x = x; this.y = y; }
        public String toString() { return "(" + x + "," + y + ")"; }
        public boolean equals(Object o) { return o instanceof Punto p && x == p.x && y == p.y; }
        public int hashCode() { return Objects.hash(x, y); }
    }

    private static int lado(Punto a, Punto b, Punto p) {
        int v = (p.y - a.y) * (b.x - a.x) - (b.y - a.y) * (p.x - a.x);
        return Integer.compare(v, 0);
    }
    private static int dist(Punto a, Punto b, Punto p) {
        return Math.abs((p.y - a.y) * (b.x - a.x) - (b.y - a.y) * (p.x - a.x));
    }

    private static void rec(List<Punto> pts, Punto a, Punto b, int s, Set<Punto> hull) {
        int idx = -1, maxD = 0;
        for (int i = 0; i < pts.size(); i++) {
            int d = dist(a, b, pts.get(i));
            if (lado(a, b, pts.get(i)) == s && d > maxD) { idx = i; maxD = d; }
        }
        if (idx == -1) { hull.add(a); hull.add(b); return; }
        Punto p = pts.get(idx);
        rec(pts, p, a, -lado(p, a, b), hull);
        rec(pts, p, b, -lado(p, b, a), hull);
    }

    public static void main(String[] args) {
        List<Punto> pts = Arrays.asList(
            new Punto(0,3), new Punto(1,1), new Punto(2,2), new Punto(4,4),
            new Punto(0,0), new Punto(1,2), new Punto(3,1), new Punto(3,3)
        );
        Punto mn = Collections.min(pts, Comparator.comparingInt(p -> p.x));
        Punto mx = Collections.max(pts, Comparator.comparingInt(p -> p.x));
        Set<Punto> hull = new LinkedHashSet<>();
        rec(pts, mn, mx, 1, hull);
        rec(pts, mn, mx, -1, hull);
        System.out.println("=== 32. Envolvente Convexa Quickhull (Java) ===");
        System.out.println("Vertices: " + hull);
    }
}
