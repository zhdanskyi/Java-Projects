import Ejercicio2.Ejercicio2;

import java.util.Scanner;
package Ejercicio2;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ejercicio2 ej = new Ejercicio2();

        int opcion;
        do {
            System.out.println("\n--- MENÚ GARAGE ---");
            System.out.println("1. Añadir coche al taller");
            System.out.println("2. Listar coches");
            System.out.println("3. Buscar coche por matrícula");
            System.out.println("4. Mostrar coste total");
            System.out.println("5. Eliminar coche por matrícula");
            System.out.println("6. Vaciar garaje");
            System.out.println("7. Salir");
            System.out.print("Selecciona opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> {
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Matrícula: ");
                    String matricula = sc.nextLine();
                    System.out.print("Coste reparación: ");
                    int reparacion = sc.nextInt();
                    sc.nextLine();

                    if (ej.anadirCoche(marca, modelo, matricula, reparacion)) {
                        System.out.println("Coche añadido correctamente.");
                    } else {
                        System.out.println("Ya existe un coche con esa matrícula.");
                    }
                }
                case 2 -> ej.listarCoches();

                case 3 -> {
                    System.out.print("Introduce matrícula a buscar: ");
                    String mat = sc.nextLine();
                    Object[] coche = ej.buscarCoche(mat);
                    if (coche != null) {
                        System.out.println("Coche encontrado: Marca=" + coche[0] + ", Modelo=" + coche[1] +
                                ", Matrícula=" + coche[2] + ", Coste=" + coche[3] + "€");
                    } else {
                        System.out.println("No se encontró el coche.");
                    }
                }
                case 4 -> System.out.println("Coste total de reparaciones: " + ej.costeTotal() + "€");

                case 5 -> {
                    System.out.print("Introduce matrícula a eliminar: ");
                    String mat = sc.nextLine();
                    if (ej.eliminarCoche(mat)) {
                        System.out.println("Coche eliminado correctamente.");
                    } else {
                        System.out.println("No se encontró el coche.");
                    }
                }

                case 6 -> {
                    ej.vaciarGaraje();
                    System.out.println("Garaje vaciado.");
                }

                case 7 -> System.out.println("Saliendo...");

                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 7);

        sc.close();
    }
}