import java.util.*;

/** Algoritmo 19: Mediana de Medianas (BFPRT) - Peor caso O(n) */
public class MedianaDeMedianas {
    public static int seleccionar(List<Integer> arr, int k) {
        if (arr.size() <= 5) {
            List<Integer> copia = new ArrayList<>(arr);
            Collections.sort(copia);
            return copia.get(k);
        }
        List<Integer> medianas = new ArrayList<>();
        for (int i = 0; i < arr.size(); i += 5) {
            List<Integer> grupo = new ArrayList<>(arr.subList(i, Math.min(i + 5, arr.size())));
            Collections.sort(grupo);
            medianas.add(grupo.get(grupo.size() / 2));
        }
        int pivote = seleccionar(medianas, medianas.size() / 2);
        List<Integer> menores = new ArrayList<>(), iguales = new ArrayList<>(), mayores = new ArrayList<>();
        for (int x : arr) {
            if (x < pivote) menores.add(x);
            else if (x == pivote) iguales.add(x);
            else mayores.add(x);
        }
        if (k < menores.size()) return seleccionar(menores, k);
        if (k < menores.size() + iguales.size()) return pivote;
        return seleccionar(mayores, k - menores.size() - iguales.size());
    }

    public static void main(String[] args) {
        List<Integer> datos = Arrays.asList(25, 17, 31, 13, 2, 44, 19, 8, 52, 11, 37, 6);
        int k = 5;
        System.out.println("=== 19. Mediana de Medianas / BFPRT (Java) ===");
        System.out.println("Elemento k=" + k + " (6to menor): " + seleccionar(datos, k));
    }
}
