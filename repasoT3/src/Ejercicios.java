import java.util.Arrays;
import java.util.Scanner;
public class Ejercicios{
private Scanner sc = new Scanner(System.in);
    public void Ejercicio1(){
        System.out.println("10 numeros: ");
        int[] numeros = new int[10]; //se crea una lista de 10 obejtos

        for (int i = 0; i < 10; i++) {  // con un for,hagamos que se llene de numeros una lista de 10
            numeros[i] = sc.nextInt();
            
        }
        for (int i = 0; i < 10; i++) { // hacemos un for para repasar cada numero y sacarlo
            System.out.println( i + ":" + numeros[i]);

        }
    }
    public void Ejercicio2(){
        System.out.println("Se generan . . .");
        int[] numeros = new int[30];
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int)(Math.random() * 10);
            suma +=numeros[i];
        }


        double media = (double) suma / numeros.length;


        System.out.println("Puntos: "+ Arrays.toString(numeros));
        System.out.println("Valores:"+suma);
        System.out.println("Media:"+ media);
                


    }
}
