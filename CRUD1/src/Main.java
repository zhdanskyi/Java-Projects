import Model.Agenda;
import Model.Persona;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Agenda agenda = new Agenda();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("1. Agregar persona");
            System.out.println("2. Borrar persona por DNI");
            System.out.println("3. Buscar persona por DNI");
            System.out.println("4. Listar personas");
            System.out.println("5. Salir");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = sc.next();
                    System.out.print("Apellido: ");
                    String apellido = sc.next();
                    System.out.print("Numero: ");
                    int numero = sc.nextInt();
                    System.out.print("DNI: ");
                    String dni = sc.next();

                    Persona p = new Persona(nombre, apellido, numero, dni);
                    agenda.agregarPersona(p);
                }

                case 2 -> {
                    System.out.print("DNI a borrar: ");
                    String dni = sc.next();
                    agenda.borrarPorDni(dni);
                }

                case 3 -> {
                    System.out.print("DNI a buscar: ");
                    String dni = sc.next();
                    Persona p = agenda.buscarPersona(dni);
                    if (p != null) System.out.println("Encontrado: " + p);
                    else System.out.println("No existe nadie con ese DNI.");
                }

                case 4 -> agenda.listar();

                case 5 -> System.out.println("Saliendo...");
            }

        } while (opcion != 5);
    }
}
