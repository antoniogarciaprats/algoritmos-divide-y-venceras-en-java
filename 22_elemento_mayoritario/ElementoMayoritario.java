/** Algoritmo 22: Elemento Mayoritario por Divide y Vencerás */
public class ElementoMayoritario {
    private static int contar(int[] arr, int izq, int der, int val) {
        int c = 0;
        for (int i = izq; i <= der; i++) if (arr[i] == val) c++;
        return c;
    }

    public static int mayoritario(int[] arr, int izq, int der) {
        if (izq == der) return arr[izq];
        int medio = izq + (der - izq) / 2;
        int mIzq = mayoritario(arr, izq, medio);
        int mDer = mayoritario(arr, medio + 1, der);
        if (mIzq == mDer) return mIzq;
        return contar(arr, izq, der, mIzq) > contar(arr, izq, der, mDer) ? mIzq : mDer;
    }

    public static void main(String[] args) {
        int[] datos = {2, 2, 1, 1, 1, 2, 2, 3, 2};
        System.out.println("=== 22. Elemento Mayoritario (Java) ===");
        System.out.println("Elemento mayoritario: " + mayoritario(datos, 0, datos.length - 1));
    }
}
