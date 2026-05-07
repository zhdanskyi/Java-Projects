package Gestion;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Garaje garaje = new Garaje();


        int opcion;
        do {
            System.out.println("Menu");
            System.out.println("1. Añadir coche al taller");
            System.out.println("2. Listar coches");
            System.out.println("3. Buscar coche");
            System.out.println("4. Mostrar costes");
            System.out.println("5. Eliminar coche");
            System.out.println("6. Vaciar garaje");
            System.out.println("7.Salir");
            opcion = sc.nextInt();
            sc.next();
            switch (opcion){
                case 1->{
                    System.out.println("Matricula: ");
                    String matricula = sc.nextLine();
                    System.out.println("Marca: ");
                    String marca = sc.nextLine();
                    System.out.println("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.println("Coste reparacion: ");
                    int reparacion = sc.nextInt();
                    Object[] coche = {matricula,marca,modelo,reparacion};
                    garaje.anadirCoche(coche);
                }
                case 2->{garaje.listarCoche();}
                case 3->{
                    System.out.println("Introuce la matricula de coche: ");
                    String mat = sc.next();
                    garaje.buscarCoche(mat);

                }
                case 4->{
                    System.out.println("Introuce tu matricula: ");
                    String mt = sc.next();
                    garaje.mostrarCostes(mt);
                }
                case 5->{
                    System.out.println("Introduce la matricula: ");
                    String matt = sc.next();
                    garaje.eliminarCoche(matt);
                }
                case 6->{garaje.vaciar();}
                case 7->{}
                default -> {
                    System.out.println("opcion no valida");
                }

            }
        }while (opcion !=5);
    }
}


