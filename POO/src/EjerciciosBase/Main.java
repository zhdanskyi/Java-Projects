package EjerciciosBase;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inroduce tus datos personales");
        System.out.println("Nombre: ");
        String nombre = sc.next();
        System.out.println("Apellido: ");
        String apellido = sc.next();
        System.out.println("DNI: ");
        String dni = sc.next();
        System.out.println("Edad: ");
        int edad = sc.nextInt();
        System.out.println("Peso: ");
        double peso = sc.nextDouble();
        System.out.println("Altura: ");
        int altura = sc.nextInt();

        Persona persona = new Persona(nombre,apellido,dni,edad,peso,altura);
        persona.mostrarDatos();

    }
}
