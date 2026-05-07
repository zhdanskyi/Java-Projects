import controller.APIcontroller;
import model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        APIcontroller controller = new APIcontroller();
        List<Product> allProducts = controller.getAll();
        List<Product> carrito = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        System.out.println("¡Productos cargados desde la API con éxito!");

        while (!salir) {
            System.out.println("\n--- MENÚ DE TIENDA ---");
            System.out.println("1. VER PRODUCTOS");
            System.out.println("2. COMPRAR PRODUCTO");
            System.out.println("3. VER CARRITO");
            System.out.println("4. VER PRODUCTO (Detalle)");
            System.out.println("5. VALIDAR COMPRA");
            System.out.println("6. SALIR");
            System.out.print("Elige una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    for (Product p : allProducts) {
                        System.out.println("ID: " + p.getId() + " - " + p.getTitle());
                    }
                    break;

                case "2":
                    System.out.print("Introduce el ID del producto que quieres comprar: ");
                    try {
                        int idComprar = Integer.parseInt(scanner.nextLine());
                        Product pComprar = buscarProducto(allProducts, idComprar);
                        if (pComprar != null) {
                            carrito.add(pComprar);
                            System.out.println("Producto añadido al carrito.");
                        } else {
                            System.out.println("Producto no encontrado.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Por favor, introduce un ID numérico válido.");
                    }
                    break;

                case "3":
                    System.out.println("\n--- TU CARRITO ---");
                    if (carrito.isEmpty()) {
                        System.out.println("El carrito está vacío.");
                    } else {
                        for (Product p : carrito) {
                            System.out.println("ID: " + p.getId() + " - " + p.getTitle() + " - $" + p.getPrice());
                        }
                    }
                    break;

                case "4":
                    System.out.print("Introduce el ID del producto para ver más detalles: ");
                    try {
                        int idVer = Integer.parseInt(scanner.nextLine());
                        Product pVer = buscarProducto(allProducts, idVer);
                        if (pVer != null) {
                            System.out.println("\n--- DETALLES DEL PRODUCTO ---");
                            System.out.println("Título: " + pVer.getTitle());
                            System.out.println("Precio: $" + pVer.getPrice());
                            System.out.println("Descripción: " + pVer.getDescription());
                            System.out.println("-----------------------------");
                        } else {
                            System.out.println("Producto no encontrado.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Por favor, introduce un ID numérico válido.");
                    }
                    break;

                case "5":
                    if (carrito.isEmpty()) {
                        System.out.println("El carrito está vacío, no hay nada que validar.");
                        break;
                    }

                    double total = 0;
                    for (Product p : carrito) {
                        total += p.getPrice();
                    }

                    System.out.println("EL TOTAL DE LA COMPRA ES: $" + total);
                    System.out.print("¿Deseas confirmar la compra? (SI / NO): ");
                    String confirmar = scanner.nextLine();

                    if (confirmar.equalsIgnoreCase("SI")) {
                        carrito.clear();
                        System.out.println("Compra realizada con éxito! El carrito ha sido vaciado.");
                    } else {
                        System.out.println("Compra cancelada. Tu carrito sigue intacto.");
                    }
                    break;

                case "6":
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        }
        scanner.close();
    }

    private static Product buscarProducto(List<Product> productos, int id) {
        for (Product p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null; // Devuelve null si no encuentra el ID
    }
}