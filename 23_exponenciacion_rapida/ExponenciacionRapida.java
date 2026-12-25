/** Algoritmo 23: Exponenciación Rápida Binaria en O(log n) */
public class ExponenciacionRapida {
    public static long potencia(long base, long exp, long mod) {
        if (exp == 0) return 1 % mod;
        long mitad = potencia(base, exp / 2, mod);
        long res = (mitad * mitad) % mod;
        if ((exp & 1L) == 1L) res = (res * (base % mod)) % mod;
        return res;
    }

    public static void main(String[] args) {
        long b = 3, e = 25, m = 1_000_000_007L;
        System.out.println("=== 23. Exponenciacion Rapida Binaria (Java) ===");
        System.out.println(b + "^" + e + " mod " + m + " = " + potencia(b, e, m));
    }
}
