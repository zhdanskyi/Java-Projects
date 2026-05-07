import model.Campeonato;
import model.Carrera;
import model.Coche;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Campeonato campeonato = new Campeonato();
        int opcion = 0;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1 inscribir participante");
            System.out.println("2 crear carrera Monza");
            System.out.println("3 iniciar campeonato");
            System.out.println("4 mostrar participantes");
            System.out.println("5 salir");
            System.out.print("opcion: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("numero invalido");
                scanner.nextLine();
                continue;
            }

            switch (opcion){
                case 1 -> {
                    System.out.print("marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("modelo: ");
                    String modelo = scanner.nextLine();
                    System.out.print("matricula: ");
                    String matricula = scanner.nextLine();
                    System.out.print("cv: ");
                    int cv = scanner.nextInt();
                    scanner.nextLine();
                    Coche c = new Coche(marca, modelo, matricula, cv);
                    campeonato.agregarParticipante(c);
                }
                case 2 -> {
                    campeonato.crearCarreraMonza(7000);
                }
                case 3 -> {
                    campeonato.iniciarCampeonato();
                }
                case 4 -> {
                    campeonato.mostrarParticipantes();
                }
                case 5 -> System.out.println("saliendo");
                default -> System.out.println("opcion no valida");
            }

        } while(opcion != 5);

        scanner.close();
    }
}
