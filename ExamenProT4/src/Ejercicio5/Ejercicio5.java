package Ejercicio5;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio5 {
    public void Ejercicio5(){
        Scanner sc = new Scanner(System.in);
        int[] array = new int[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = (int)(Math.random()*20);
        }

        int opcion = 0;
        do {
            System.out.println("Que quieres hacer?");
            System.out.println("1.Imprimir array");
            System.out.println("2.Mover a la izquierda");
            System.out.println("3.Invertir");
            opcion = sc.nextInt();

            switch (opcion){
                case 1 ->{
                    System.out.println("El array es: "+ Arrays.toString(array));
                }case 2 ->{
                    int izq = array[array.length - 1];
                    for (int i  = array.length;i > 0;i--) {
                        array[i] = array[i-1];
                    }
                    array[0] = izq;
                    System.out.println("Moviendo a izquierda: "+izq);
                }case 3 ->{
                    int invertir = 0;
                    for (int i = 0; i < array.length; i++) {
                        invertir = array[i] - array.length;
                        System.out.println("Array inverso : "+ Arrays.toString(array));

                    }
                }

            }
        }while (opcion!=4);



    }

}
