/** Algoritmo 08: Búsqueda Ternaria en función unimodal */
public class BusquedaTernaria {
    public static double f(double x) {
        return -(x - 3.5) * (x - 3.5) + 12.0;
    }

    public static double buscarMaximo(double izq, double der, double eps) {
        while (der - izq > eps) {
            double m1 = izq + (der - izq) / 3.0;
            double m2 = der - (der - izq) / 3.0;
            if (f(m1) < f(m2)) izq = m1;
            else der = m2;
        }
        return (izq + der) / 2.0;
    }

    public static void main(String[] args) {
        double xMax = buscarMaximo(-10.0, 10.0, 1e-7);
        System.out.println("=== 08. Busqueda Ternaria (Java) ===");
        System.out.printf("Maximo en x = %.6f, f(x) = %.6f%n", xMax, f(xMax));
    }
}
