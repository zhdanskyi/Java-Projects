package Ejercicio6;

import java.util.Arrays;
import java.util.Enumeration;
import java.util.Scanner;

public class Ejejrcicio6 {
    public void ArraysCalculo() {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[10];

        System.out.println("Introduce las 10 notas: ");
        for (int i = 0; i < notas.length; i++) {
            notas[i] = sc.nextInt();

        }

        //media :
        int suma = 0;
        for (double item : notas) {
            suma += item;
        }
        double media = suma / notas.length;

        System.out.println("La nota media es: " + media);

        double maximo = notas[0];
        double minimo = notas[0];

        for (double item : notas) {
            if (item > maximo) {
                maximo = item;
            }
        }
        System.out.println("LA nota mas alta es: " + maximo);

        for (double item : notas) {
            if (item < minimo) {
                minimo = item;

            }
        }
        System.out.println("La nota mas baja es: " + minimo);

        //cuantos han aprobado




    }
}
