package Ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
    public void Array1() {
        Scanner sc = new Scanner(System.in);
        String[] palabras = new String[]{"Holas", "Manza", "Rojos", "Verde", "Aguas", "Madre", "Pedro", "Perro", "Gatos", "Tacos"};

        String palabraSecreta = palabras[(int) (Math.random() * palabras.length)];
        int intentos = 5;
        do {

            System.out.println("Introduce tu palabra para adivinar: ");
            String palabraUser = sc.next();
            for (intentos = 1; intentos <= 5; intentos++) {
                if (palabraUser.equalsIgnoreCase(palabraSecreta)) {
                    System.out.println("Adivinaste la palabra: " + palabraSecreta);

                } else {
                    System.out.println("No adivinatse, sigue");

                }
                System.out.println("Queda: " + intentos + " intentos");
            }

        }while (intentos > 1);
    }
}
