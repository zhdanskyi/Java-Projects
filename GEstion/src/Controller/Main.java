package Controller;

import javax.xml.transform.Source;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Gestion gestion = new Gestion();


        int opcion;
        do {

            System.out.println("1.Crear pedido");
            System.out.println("2.Servir pedido");
            System.out.println("3.Ver pendientes");
            System.out.println("4.Ver caja");
            System.out.println("5.Salir");
            opcion = sc.nextInt();
            switch (opcion){
                case 1->{
                    System.out.println("Introduce tu nombre: ");
                    String nombre = sc.nextLine();
                    System.out.println("Elige el tamano de pizza(S,M,XL): ");
                    String tamano = sc.nextLine();
                    System.out.println("Elige los ingredientes de tu pizza(Carne,Queso,Tomate,Salsa,Chorizo): ");
                    String ingredientes = sc.nextLine();
                    int id = (int)(Math.random()*100)+1;
                    System.out.println("id: "+id);


                    gestion.crearPizza(nombre,tamano,ingredientes,id);

                }
                case 2 ->{
                    System.out.println("Introduce el ID: ");
                    int id = sc.nextInt();
                    gestion.servirPedido(id);


                }
            }


        }while (opcion!=5);




    }
}
