/** Algoritmo 35: Torres de Hanói */
public class TorresDeHanoi {
    public static void hanoi(int n, char origen, char auxiliar, char destino) {
        if (n == 1) {
            System.out.println("Mover disco 1: " + origen + " -> " + destino);
            return;
        }
        hanoi(n - 1, origen, destino, auxiliar);
        System.out.println("Mover disco " + n + ": " + origen + " -> " + destino);
        hanoi(n - 1, auxiliar, origen, destino);
    }

    public static void main(String[] args) {
        System.out.println("=== 35. Torres de Hanoi (n=3) (Java) ===");
        hanoi(3, 'A', 'B', 'C');
    }
}
