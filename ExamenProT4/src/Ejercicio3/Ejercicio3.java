package Ejercicio3;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio3 {
    public void Ejercicio3(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el tamano de las matrices: ");

        int tamano = sc.nextInt();

        int[][] array1 = new int[tamano][tamano];
        int[][] array2 = new int[tamano][tamano];

        //sumar array:(suma de celdas)

        int[][] sumaMatrices = new int[tamano][tamano];
        for (int i = 0; i < array1.length; i++) {

        }




        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1.length; j++) {
                array1[i][j] = (int)(Math.random() * 50);

            }
        }
        System.out.println("Primer array: ");
        for (int[] item:array1){
            for (int i:item){
                System.out.print(i + " ");
            }
            System.out.println();


        }

        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j < array2.length; j++) {
                array2[i][j] = (int)(Math.random() * 50);

            }

        }
        System.out.println("Segundo array : ");
        for (int[] item:array2){
            for (int i:item){
                System.out.print(i + " ");
            }
            System.out.println();


        }

        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1.length; j++) {



            }

        }



    }
}
