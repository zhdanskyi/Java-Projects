package Ejercicio1;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio1 {
    public void Ejercicio1(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Inroduce la cantidad de datosm que quieres guardar: ");
        int datos = sc.nextInt();

        int[] numeros = new int[datos];


        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int)(Math.random()*21);

        }
        // mostrar extremos:

        int min = numeros[0];
        int max = numeros[0];


        //numero minimo:
        for (int num:numeros){
            if (num<min){
                min=num;
            }
        }

        //numero maximo:
        for (int num:numeros){
            if (num>max){
                max=num;
            }
        }
        //mostrar extremos:
        System.out.println("Mostrar extremos");
        System.out.println("Min: "+min);
        System.out.println("Max: "+max);


        //mostrar par impar:

        int par = 0;
        int impares = 0;
        for (int num:numeros){
            if (num  % 2 == 0){
                par++;

            }else {
                impares++;
            }
        }

        System.out.println("Mostar pares/impares");
        System.out.println("pares: "+par);
        System.out.println("Impar : "+impares);


        System.out.println("Numero a buscar en la lista: ");
        int numeroBuscado = sc.nextInt();

        int repeticiones = 0;


        for (int num:numeros){
            if (num == numeroBuscado){
                repeticiones++;
            }
        }
        System.out.println("Mostrar repeticiones");
        System.out.println("El numero :  " +  numeroBuscado + "Ha salido : " + repeticiones + " veces");





    }

}
