import model.CarreraCoches;
import model.Coche;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        CarreraCoches monza = new CarreraCoches(7000);

        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Inscribir participante");
            System.out.println("2. Iniciar carrera");
            System.out.println("3. Mostrar clasificación");
            System.out.println("4. Repartir puntos");
            System.out.println("5. Salir");
            System.out.print("¿Qué quieres hacer? ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // limpiar buffer
            } else {
                System.out.println("Por favor, introduce un número válido.");
                scanner.nextLine(); // limpiar buffer
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    System.out.print("Indica marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("Indica modelo: ");
                    String modelo = scanner.nextLine();
                    System.out.print("Indica matrícula: ");
                    String matricula = scanner.nextLine();
                    System.out.print("Indica CV: ");
                    int cv = 0;
                    if (scanner.hasNextInt()) {
                        cv = scanner.nextInt();
                        scanner.nextLine(); // limpiar buffer
                    } else {
                        System.out.println("CV inválido, se asignará 0.");
                        scanner.nextLine(); // limpiar buffer
                    }
                    monza.inscribirParticipante(new Coche(marca, modelo, matricula, cv, 0,0));
                    System.out.println("Coche inscrito correctamente.");
                }
                case 2 -> monza.iniciarCarrera();
                case 3 -> monza.mostrarClasificacion();
                case 4 -> monza.repartirPuntos();
                case 5 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida. Intenta de nuevo.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}
