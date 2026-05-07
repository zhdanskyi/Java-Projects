package Ejercicios;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ejercicios ejercicios = new Ejercicios();
        //listaContactos = []
        //ejercicios.listarContactos();
        /*
        ejercicios.anadirContactos(new Object[]{"Vitalii","vitalii@gmail.com", 123123,17});
        ejercicios.anadirContactos(new Object[]{"Vitalii3","3vitalii@gmail.com", 32123123,3317});
        ejercicios.listarContactos();

         */

        int opcion;
        do {

            System.out.println("Que quieres hacer: ");
            System.out.println("1.Anadir");
            System.out.println("2.Listar");
            System.out.println("3.Buscar");
            System.out.println("4.Eliminar");
            System.out.println("5.Borrar nombre");
            System.out.println("6.Ordenar usuarios");
            System.out.println("salir");
            opcion = sc.nextInt();
            switch (opcion) {
            case 1 ->{
                System.out.println("Indica el nombre: ");
                String nombre = sc.next();
                System.out.println("Indicica el correo: ");
                String correo = sc.next();
                System.out.println("Indica telefono: ");
                int telefono = sc.nextInt();
                System.out.println("Indica la edad: ");
                int edad = sc.nextInt();
                ejercicios.anadirContactos(new Object[]{nombre,correo,telefono,edad});
            }
            case 2 ->{
                ejercicios.listarContactos();
            }
            case 3 ->{
                System.out.println("dime el nombre que quieres anadir: ");
                String nombre = sc.next();
                Object[] contactoBuscado = ejercicios.buscarContactoNombre(nombre);

                if (contactoBuscado==null){
                    System.out.println("Imprimiendo los datos");
                    for (Object contacto : contactoBuscado){
                        System.out.println("\t"+contacto);
                    }
                }

            }
            case 4->{
                System.out.println("Que correo quieres borrar?: ");
                String correo = sc.next();
                ejercicios.eliminarObjeto(correo);
            }
            case 5->{
                System.out.println("Nombre que quires borrar: ");
                String nombre  = sc.next();
                ejercicios.eliminarNombre(nombre);
            }
            case 6->{
                ejercicios.ordenarLista();
            }
            case 7 ->{
                System.out.println("Vaciando la lista ");
                ejercicios.vaciarLista();
            }
            }
        }while(opcion!=5);





    }
}
