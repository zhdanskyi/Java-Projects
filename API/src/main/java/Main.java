import controller.APIcontroller;
import model.Movie;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        APIcontroller controller = new APIcontroller();

        Scanner scanner = new Scanner(System.in);
        List<Movie> lastResults = null;


        while (true) {
            System.out.println("\n-Find your Movie");
            System.out.println("1. Busqueda General / Particular");
            System.out.println("2. exportar ultima busqueda'");
            System.out.println("3. Modificar URL base de la API");
            System.out.println("4. Salir");

            System.out.print("selecciona una opcion: ");

            String option = scanner.nextLine();

            try {
                switch (option) {
                    case "1":
                        System.out.print("Introduce el nombre de la peli: ");

                        String query = scanner.nextLine();

                        lastResults = controller.searchMovies(query);

                        if (lastResults.isEmpty()) {

                            System.out.println("No se encontraron resultados para: " + query);

                        } else {


                            System.out.println("\nRESULTADOS ENCONTRADOS");
                            lastResults.forEach(System.out::println);
                        }
                        break;

                    case "2":
                        if (lastResults == null || lastResults.isEmpty()) {
                            System.out.println("Error");
                        } else {
                            System.out.print("Nombre del archivo (ejemplo: peliculas.csv): ");
                            String fileName = scanner.nextLine();


                            if (!fileName.toLowerCase().endsWith(".csv")) {
                                fileName += ".csv";
                            }

                            controller.exportToCSV(lastResults, fileName);
                            System.out.println("Archivo guardado en src/main/java/ficheros");
                        }
                        break;

                    case "3":
                        System.out.println("URL actual: " + controller.getBaseUrl());
                        System.out.print("Introduce la nueva URL base: ");
                        String newUrl = scanner.nextLine();

                        if (!newUrl.isBlank()) {
                            controller.setBaseUrl(newUrl);
                            System.out.println("URL actualizada correctamente.");
                        } else {
                            System.out.println("Operacion cancelada.URL no puede estar vacia");
                        }
                        break;

                    case "4":
                        System.out.println("Saliendo");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Opcion no valida");
                }
            } catch (Exception e) {
                System.err.println("Ha ocurrido un error: " + e.getMessage());
            }
        }
    }
}