import java.math.BigInteger;

/** Algoritmo 25: Multiplicación Rápida de Enteros Grandes (Karatsuba con BigInteger) */
public class Karatsuba {
    public static BigInteger multiplicar(BigInteger x, BigInteger y) {
        int n = Math.max(x.bitLength(), y.bitLength());
        if (n <= 64) return x.multiply(y);
        int m = (n + 1) / 2;
        BigInteger a = x.shiftRight(m);
        BigInteger b = x.subtract(a.shiftLeft(m));
        BigInteger c = y.shiftRight(m);
        BigInteger d = y.subtract(c.shiftLeft(m));
        BigInteger z2 = multiplicar(a, c);
        BigInteger z0 = multiplicar(b, d);
        BigInteger z1 = multiplicar(a.add(b), c.add(d)).subtract(z2).subtract(z0);
        return z2.shiftLeft(2 * m).add(z1.shiftLeft(m)).add(z0);
    }

    public static void main(String[] args) {
        BigInteger x = new BigInteger("123456789012345678901234567890");
        BigInteger y = new BigInteger("987654321098765432109876543210");
        System.out.println("=== 25. Algoritmo de Karatsuba (Java) ===");
        System.out.println("Resultado: " + multiplicar(x, y));
    }
}
