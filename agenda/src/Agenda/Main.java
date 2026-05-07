package Agenda;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();



        int opcion;

        do {
            System.out.println("Que quieres hacer?");
            System.out.println("1.Agregar");
            System.out.println("2.Buscar persona");
            System.out.println("3.Borrar persona");
            System.out.println("4.Listar personas");
            System.out.println("5.Salir");
            opcion = sc.nextInt();
            switch (opcion){
                case 1->{
                    System.out.println("Nombre: ");
                    String nombre = sc.next();
                    System.out.println("Apellido: ");
                    String apellido = sc.next();
                    System.out.println("Telefono: ");
                    int telefono = sc.nextInt();
                    System.out.println("DNI: ");
                    String dni = sc.next();

                    agenda.anadirPersona(nombre,apellido,telefono,dni);

                }
                case 2->{
                    System.out.println("Introduce el dni de la persona: ");
                    String dn = sc.next();
                    Object[] persona = agenda.buscarPersona(dn);
                    if (persona != null){
                        System.out.println("Persona encontarda con exito:");
                    }else {
                        System.out.println("Persona no encontrada");
                    }
                }
                case 3->{}
                case 4->{}
                case 5->{}


            }


        }while (opcion!=6);
    }
}
