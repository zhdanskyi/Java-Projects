import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MainMetodos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Excepciones
        int a=0,b=0;
        int opcion = 0;
        ArrayList<int[]> listaNumeros = new ArrayList<>();
        do {

                System.out.println("Introduce tu primer numero: ");
                a = sc.nextInt();
                System.out.println("Introduce tu segundo numero: ");
                b = sc.nextInt();
                int suma = a+b;
                int mult=a*b;
                int divi = a/b;
                int resta= a-b;
                System.out.println("suma = " + suma);
                System.out.println("divi = " + divi);
                System.out.println("mult = " + mult);
                System.out.println("resta = " + resta);
                listaNumeros.add(new int[]{suma,resta,divi,mult});

                System.out.println("Quieres volver a operar (1 SI, 2 NO)");
                opcion = sc.nextInt();

        }while (opcion==1);

    }
}