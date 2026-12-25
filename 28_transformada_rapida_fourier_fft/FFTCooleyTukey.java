/** Algoritmo 28: Transformada Rápida de Fourier (FFT Cooley-Tukey) */
public class FFTCooleyTukey {
    static class Complejo {
        double re, im;
        Complejo(double r, double i) { re = r; im = i; }
        Complejo add(Complejo o) { return new Complejo(re + o.re, im + o.im); }
        Complejo sub(Complejo o) { return new Complejo(re - o.re, im - o.im); }
        Complejo mul(Complejo o) { return new Complejo(re*o.re - im*o.im, re*o.im + im*o.re); }
    }

    public static Complejo[] fft(Complejo[] a) {
        int n = a.length;
        if (n == 1) return new Complejo[]{a[0]};
        Complejo[] par = new Complejo[n / 2], impar = new Complejo[n / 2];
        for (int i = 0; i < n / 2; i++) { par[i] = a[2 * i]; impar[i] = a[2 * i + 1]; }
        Complejo[] yPar = fft(par), yImpar = fft(impar), y = new Complejo[n];
        for (int k = 0; k < n / 2; k++) {
            double ang = -2.0 * Math.PI * k / n;
            Complejo w = new Complejo(Math.cos(ang), Math.sin(ang));
            Complejo t = w.mul(yImpar[k]);
            y[k] = yPar[k].add(t);
            y[k + n / 2] = yPar[k].sub(t);
        }
        return y;
    }

    public static void main(String[] args) {
        Complejo[] senal = {new Complejo(1,0), new Complejo(2,0), new Complejo(3,0), new Complejo(4,0)};
        Complejo[] res = fft(senal);
        System.out.println("=== 28. FFT Cooley-Tukey (Java) ===");
        for (int i = 0; i < res.length; i++)
            System.out.printf("X[%d] = %.2f %+.2fi%n", i, res[i].re, res[i].im);
    }
}
