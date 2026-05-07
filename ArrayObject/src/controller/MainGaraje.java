package controller;
import controller.Garaje;
import java.util.Scanner;

public class MainGaraje {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //listCoches = new Object[5][6] acumulado=0.0
        Garaje garaje1 = new Garaje();
        //listaCoches acumulados=0.0
        Garaje garaje = new Garaje();//null
        int opcion;
        do {
            System.out.println("*Menu para gestionar coches*");
            System.out.println("1.Agregar coches al garaje");
            System.out.println("2.Listar coches al garaje");
            System.out.println("3.Que opcion quieres hacer?: ");
            System.out.println("4.Quieres arreglar el coche?");
            opcion = sc.nextInt();


            switch (opcion) {
                case 1 -> {
                    System.out.println("Dime la  matricula de coche:");
                    String matricula = sc.next();
                    System.out.println("DIme la marca de coche: ");
                    String marca = sc.next();
                    System.out.println("Dinme el modelo: ");
                    String modelo = sc.next();
                    System.out.println("Dime los caballos: ");
                    int cv = sc.nextInt();
                    System.out.println("Dime el tipo de a veria: ");
                    String averia = sc.next();
                    garaje.admitirCoche(matricula, marca, modelo, cv, averia);
                }case 2 ->{
                    garaje.listaCoches();
                }case 3->{
                    System.out.println("saliendo");
                }case 4->{
                    System.out.println("Que coches quieres arreglar?");
                    String matricula = sc.next();
                    garaje.arreglarCoche(matricula);
                }
                case 5 ->{

                }
            }

        }while (opcion!=5);
    }
}
