import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce numeros separados por espacios:");
        String entrada = sc.nextLine();
        String[] partes = entrada.trim().split("\\s+");
        List<Integer> numeros = new ArrayList<>();
        for (String p : partes) {
            numeros.add(Integer.parseInt(p));
        }
        Collections.shuffle(numeros);
        System.out.println("\nGrupos aleatorios de 4:");
        for (int i = 0; i < numeros.size(); i++) {
            if (i % 4 == 0) {
                System.out.println();
            }
            System.out.print(numeros.get(i) + " ");
        }
        sc.close();
    }
}
