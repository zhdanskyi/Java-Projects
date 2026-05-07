import Coches.Coche;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //menu donde se pide la marca
        //1 crear coche
        //2 mosrtar datos de coches
        //3 reprogramar caballos
        //4 ide un numero que se  le sumara los caballos
        //5Contratar accesoio
        //6 eliminar coches
        int opcion;

        Coche coche = null;





        do {
            System.out.println("----Menu----");
            System.out.println("1.Crear");
            System.out.println("2.Mostrar");
            System.out.println("3.Reprogramar");
            System.out.println("4.sumar caballos");
            System.out.println("5.Accesorio");
            opcion = sc.nextInt();
            switch (opcion){
                case 1->{
                    System.out.println("Escribe la marca del coche: ");
                    String marca = sc.next();
                    System.out.println("Escribe el mnodelo de coche: ");
                    String modelo = sc.next();
                    System.out.println("Escribe el tipo de coche: ");
                    String tipo = sc.next();
                    System.out.println("CC: ");
                    int cc = sc.nextInt();
                    System.out.println("CV: ");
                    int cv = sc.nextInt();
                    coche = new Coche(marca,modelo,tipo,cc,cv);

                    

                }
                case 2->{
                    if (coche!=null){coche.anadirCoche();};}
                case 3->{}
                case 4->{}
                case 5->{}
            }
        }while (opcion<=6);
        


    }

}
