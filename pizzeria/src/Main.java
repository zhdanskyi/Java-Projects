import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Gestion gestion = new Gestion();


        int opcion;
        do {
            System.out.println("     MENU   ");
            System.out.println("1. Add pedido");
            System.out.println("2. Servir pedido");
            System.out.println("3. Ver pendientes");
            System.out.println("4. Ver caja");
            System.out.println("5. Salir del menu");
            System.out.print("¿Qué eliges? ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> {
                    System.out.println("Introduzca nombre:");
                    String nombre = scanner.nextLine();

                    System.out.println("Introduzca tamaño (s/m/xl):");
                    String tamanio = scanner.nextLine().toLowerCase();
                    System.out.println("Introduce los ingredientes: ");
                    String ingredientes = scanner.nextLine();

                    gestion.addPedido(nombre,tamanio,ingredientes);
                }
                case 2 -> {
                    System.out.println("Servir pedido (a implementar)");
                }
                case 3 -> {
                    System.out.println("Ver pendientes (a implementar)");
                }
                case 4 -> {
                    System.out.println("Ver caja (a implementar)");
                }
                case 5 -> {
                    System.out.println("Saliendo del menú...");
                }
                default -> {
                    System.out.println("Opción no válida");
                }
            }

        } while (opcion != 5);
    }
}

