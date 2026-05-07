import controller.Orientacion;
import controller.Terreno;
import model.Casa;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        Casa casa = null;



        do {
            System.out.println("Que operacion quieres hacer?");
            System.out.println("1.Crear el terreno");
            System.out.println("2.Crear una casa");
            System.out.println("3.Mostrar los datos de la casa");
            System.out.println("4.Crer una habitacion en la casa");
            System.out.println("5.Crear una piscina en la casa");
            System.out.println("5.Crear un anexo en la vivienda");
            System.out.println("6.Crear una habitacion con m2 superiores a los de la casa");
            System.out.println("7.Mostrar los datos de la casa");
            opcion = sc.nextInt();
            switch (opcion){
                case 1->{
                    System.out.println("Introduce lso metros cuadrados: ");
                    double metrosCuadrados = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Escribe la orientacion:(SUR,NORTE,ESTE,OESTE)");
                    Orientacion orientacion = Orientacion.valueOf(sc.nextLine().toUpperCase());
                    System.out.println("Escribe la valoracion de la casa: ");
                    double valoracion = sc.nextDouble();
                    Terreno terreno = new Terreno(metrosCuadrados,orientacion,valoracion);
                    System.out.println("El terreno se ha creado con exito");
                }
                case 2->{
                    System.out.println("Introduce los metros cuadrados de la casa");
                    double m2 = sc.nextDouble();
                    System.out.println("Cuantas habitaciones tiene?:");
                    int habitaciones = sc.nextInt();
                    System.out.println("Tiene piscina la casa?");
                    boolean piscina = sc.nextBoolean();
                    System.out.println("Cuantos m2 ocupados tiene?");
                    int m2ocupados = sc.nextInt();
                    casa = new Casa((int) m2,piscina,m2ocupados,habitaciones);
                    System.out.println("La casa se ha creado con exito");


                }
                case 3->{
                    System.out.println(casa);
                }
                case 4->{}
                case 5->{}
                case 6->{}
                case 7->{}


            }

        }while(opcion!=7);


    }
}