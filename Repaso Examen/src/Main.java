import controller.Empresa;
import model.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Empresa autosCes = null;
        int opcion;

        do {
            System.out.println("\n--- MENÚ AUTOS CES ---");
            System.out.println("1. Crear una empresa");
            System.out.println("2. Registrar un vehículo de cada tipo");
            System.out.println("3. Reparar un vehículo de tipo bici y patinete");
            System.out.println("4. Reparar un vehículo de tipo moto");
            System.out.println("5. Mostrar información de todos los vehículos");
            System.out.println("6. Vender 3 vehículos");
            System.out.println("7. Mostrar la caja de la tienda");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    autosCes = new Empresa();
                    System.out.println("Empresa creada.");
                    break;
                case 2:
                    if (autosCes == null) { System.out.println("Cree primero la empresa."); break; }
                    autosCes.agregarVehiculo(new Coche("C1", "Audi", "A3", Estado.SEMINUEVO, 20000, 150, 2000));
                    autosCes.agregarVehiculo(new Moto("M1", "Honda", "CBR", Estado.USADO, 5000, "Cadena", 180));
                    autosCes.agregarVehiculo(new Patinete("P1", "Xiaomi", "Pro2", Estado.NUEVO, 400, 45));
                    autosCes.agregarVehiculo(new Bicicleta("B1", "Orbea", "Alma", Estado.USADO, 1200, "mtb"));
                    System.out.println("Vehículos registrados.");
                    break;
                case 3:
                    try {
                        autosCes.repararVehiculo("B1");
                        autosCes.repararVehiculo("P1");
                    } catch (Exception e) { System.out.println(e.getMessage()); }
                    break;
                case 4:
                    try {
                        autosCes.repararVehiculo("M1");
                    } catch (Exception e) { System.out.println(e.getMessage()); } // Saltará el error [cite: 27]
                    break;
                case 5:
                    autosCes.mostrarStock();
                    break;
                case 6:
                    autosCes.venderVehiculo("C1");
                    autosCes.venderVehiculo("P1");
                    autosCes.venderVehiculo("B1");
                    break;
                case 7:
                    System.out.println("Caja total: " + autosCes.getCaja() + "€");
                    break;
            }
        } while (opcion != 0);
    }
}