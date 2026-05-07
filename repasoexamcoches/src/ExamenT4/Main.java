package ExamenT4;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Garaje garaje = new Garaje();


        int opcion;


        do {
            System.out.println("Que quieres hacer? ");
            System.out.println("1.Anadir coches");
            System.out.println("2.Listar coches");
            System.out.println("3.Buscar coches");
            System.out.println("4.Mostrar coches");
            System.out.println("5.Eliminar coche(matricula)");
            System.out.println("6.Vaciar garaje");
            System.out.println("7.Salir");
            opcion = sc.nextInt();
            sc.next();
            switch (opcion){
                case 1->{
                    System.out.println("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.println("Marca: ");
                    String marca = sc.nextLine();
                    System.out.println("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.println("Coste: ");
                    int reparacion = sc.nextInt();
                    System.out.println("Matricula: ");
                    String matricula = sc.nextLine();
                    garaje.anadirCoche(marca,modelo,reparacion,matricula);
                    if (garaje.anadirCoche(marca,modelo,reparacion,matricula)){
                        System.out.println("El coche se ha andido con exito");
                    }else{
                        System.out.println("Ya existe un coche con esa matricula");
                    }
                }
                case 2->{
                    garaje.listarCoche();
                }
                case 3->{
                    System.out.println("Introduce la matricula de coche: ");
                    String mat = sc.next();
                    Object[] coche = garaje.buscarCoche(mat);

                    if (coche !=null){
                        System.out.println("Coche encontrado con exito: ");
                        //falta poner los datos de coche por poscion
                    }else {
                        System.out.println("No se encontro el coche");
                    }
                }
                case 4->{
                    System.out.println("Introduce la matricula para eliminar: ");
                    String matric = sc.next();

                    if (garaje.eliminarCoche(matric)){
                        System.out.println("Coche eliminado correctamenete");

                    }else {
                        System.out.println("NO se encontro el coche");
                    }
                }
                case 5->{}
                case 6->{}
                case 7->{}
            }



        }while (opcion!=8);
    }
}
