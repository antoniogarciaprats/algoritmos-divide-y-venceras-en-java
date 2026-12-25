import java.util.*;

/** Algoritmo 31: Par de Puntos Más Cercanos en el Plano (Shamos-Hoey) */
public class ParPuntosCercanos {
    static class Punto {
        double x, y;
        Punto(double x, double y) { this.x = x; this.y = y; }
    }

    private static double dist(Punto a, Punto b) { return Math.hypot(a.x - b.x, a.y - b.y); }

    private static double rec(Punto[] pts, int izq, int der) {
        if (der - izq <= 3) {
            double m = Double.MAX_VALUE;
            for (int i = izq; i < der; i++)
                for (int j = i + 1; j < der; j++) m = Math.min(m, dist(pts[i], pts[j]));
            return m;
        }
        int mid = izq + (der - izq) / 2;
        double midX = pts[mid].x;
        double d = Math.min(rec(pts, izq, mid), rec(pts, mid, der));
        List<Punto> franja = new ArrayList<>();
        for (int i = izq; i < der; i++) if (Math.abs(pts[i].x - midX) < d) franja.add(pts[i]);
        franja.sort(Comparator.comparingDouble(p -> p.y));
        for (int i = 0; i < franja.size(); i++)
            for (int j = i + 1; j < franja.size() && (franja.get(j).y - franja.get(i).y) < d; j++)
                d = Math.min(d, dist(franja.get(i), franja.get(j)));
        return d;
    }

    public static void main(String[] args) {
        Punto[] pts = {new Punto(2,3), new Punto(12,30), new Punto(40,50),
                       new Punto(5,1), new Punto(12,10), new Punto(3,4)};
        Arrays.sort(pts, Comparator.comparingDouble(p -> p.x));
        System.out.println("=== 31. Par de Puntos Mas Cercanos (Java) ===");
        System.out.printf("Distancia minima: %.4f%n", rec(pts, 0, pts.length));
    }
}
