package Ejercicio4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();

        int opcion =0;


        do {
            System.out.println("Que quieres hacer?:");
            System.out.println("1.Anadir contactos");
            System.out.println("2.Listar contactos");
            System.out.println("3.Bucar persona");
            System.out.println("Salir.");
            opcion = sc.nextInt();
            switch (opcion){
                case 1->{
                    System.out.println("Nombre: ");
                    String nombre = sc.next();
                    System.out.println("Telefono: ");
                    int telefono =sc.nextInt();
                    System.out.println("Correo: ");



                }case 2 ->{


                }case 3->{

                }
            }

        }while (opcion!=4);









    }



}
