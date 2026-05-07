package Ejercicio2;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio2 {
    public void Ejercicio2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce tus numeros( 1 - 49): ");


        //user:
        int[] userNum = new int[6];
        for (int i = 0; i < userNum.length; i++) {
            userNum[i] = sc.nextInt();

        }
        //sistema:
        int[] numeros = new int[6];
        //meter numeros aleatorios:
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 50) + 1;
        }
        System.out.println("NUmeros sistema: " + Arrays.toString(numeros));
        //
        int acertado = 0;
        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < userNum.length; j++) {
                if (numeros[i] == userNum[j]){
                    System.out.println("Has acertado");
                }
            }
        }
        //numeros acertados:
        for (int i = 0; i < numeros.length; i++) {
            for (int item:userNum){
                if (acertado>0){
                    acertado =+ item;
                }

            }
            System.out.println("Has acertado estos numeros: "+acertado);
        }
    }


}

