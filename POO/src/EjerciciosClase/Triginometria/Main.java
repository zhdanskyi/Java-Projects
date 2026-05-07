package EjerciciosClase.Triginometria;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Triangulo triangulo = new Triangulo();
        Cuadrado cuadrado = new Cuadrado();






        int opcion;
        do {
            System.out.println("Que figura quieres trabajar?");
            System.out.println("1.Circulo");
            System.out.println("2.Triangulo");
            System.out.println("3.Cuadrado");
            opcion = sc.nextInt();
            switch (opcion){
                case 1->{
                    System.out.println("Indica el radio de circulo: ");
                    int radio = sc.nextInt();
                    Circulo circulo = new Circulo();
                    System.out.println("Los datosde circulo son: ");
                    circulo.mostrarDatos();


                }
                case 2->{
                    System.out.println("Base: ");
                    int base = sc.nextInt();
                    System.out.println("Altura: ");
                    int altura = sc.nextInt();
                    System.out.println("Operacion: ");
                    int area = sc.nextInt();


                }
                case 3->{
                    System.out.println("Base: ");
                    int base = sc.nextInt();
                    System.out.println("Altura: ");
                    int altura = sc.nextInt();
                    System.out.println("Operacion: ");
                    int area = sc.nextInt();
                    System.out.println("Los  datos de cuadrado son: ");

                }
                case 4->{
                    System.out.println("Salir");
                }
            }

        }while (opcion<=4);


    }
}
