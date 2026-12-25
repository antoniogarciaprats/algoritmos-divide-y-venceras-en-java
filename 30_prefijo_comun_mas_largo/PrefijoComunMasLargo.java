/** Algoritmo 30: Prefijo Común Más Largo por Divide y Vencerás */
public class PrefijoComunMasLargo {
    private static String combinar(String a, String b) {
        int i = 0, lim = Math.min(a.length(), b.length());
        while (i < lim && a.charAt(i) == b.charAt(i)) i++;
        return a.substring(0, i);
    }

    public static String lcp(String[] v, int izq, int der) {
        if (izq == der) return v[izq];
        int medio = izq + (der - izq) / 2;
        return combinar(lcp(v, izq, medio), lcp(v, medio + 1, der));
    }

    public static void main(String[] args) {
        String[] palabras = {"algoritmo", "algoritmia", "algodon", "alguien"};
        System.out.println("=== 30. Prefijo Comun Mas Largo (Java) ===");
        System.out.println("Prefijo comun: \"" + lcp(palabras, 0, palabras.length - 1) + "\"");
    }
}
