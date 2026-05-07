import APIcontroller.APIcontroller;
import model.Producto;
import modelDTO.productoDTO;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        APIcontroller apIcontroller = new APIcontroller();
        productoDTO miProductoDTO = new productoDTO();

        int opcion;

        do {
            System.out.println("Que operacion quieres realizar?");
            System.out.println("1.Importar productos");
            System.out.println("2.Ver catalogo");
            System.out.println("3.Anadir producto");
            System.out.println("4.Actualizar producto");
            System.out.println("5.Eliminar producto");
            System.out.println("6.Salir de programa");
            opcion = sc.nextInt();
            switch (opcion){
                case 1->{
                    apIcontroller.importarProductosApi(miProductoDTO);
                }
                case 2 ->{
                    miProductoDTO.getAllProductos();
                }
                case 3->{
                    System.out.println("ID de producto :");
                    int id = sc.nextInt();
                    System.out.println("Nombre de producto: ");
                    String nombre = sc.nextLine();
                    System.out.println("Precio de producto: ");
                    int precio = sc.nextInt();
                    System.out.println("Descripcion de producto: ");
                    String descripcion = sc.nextLine();
                    miProductoDTO.addProducto(new Producto(id,nombre,precio,descripcion));

                }
                case 4->{
                    System.out.println("Introduce el nombre del producto");
                    String nombre = sc.nextLine();
                    System.out.println("Precio");
                    int precio = sc.nextInt();
                    System.out.println("Descripcion ");
                    String descripcion = sc.nextLine();
                    System.out.println("ID");
                    int id = sc.nextInt();

                    miProductoDTO.updateProducto(new Producto(nombre,precio,descripcion,id);
                }
            }
        }while (opcion>=7);
    }
}
