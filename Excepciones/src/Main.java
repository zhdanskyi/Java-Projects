import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion = 0;
        ArrayList<int[]> listaNumeros = new ArrayList<>();
        Operaciones operaciones = new Operaciones();

        do {
            try {
                System.out.println("Introduce tu primer numero: ");
                int a = sc.nextInt();
                System.out.println("Introduce tu segundo numero: ");
                int b = sc.nextInt();

                int suma = operaciones.sumar(a, b);
                int resta = operaciones.resta(a, b);
                int mult = operaciones.mult(a, b);
                int divi = operaciones.divi(a, b);

                System.out.println("suma = " + suma);
                System.out.println("divi = " + divi);
                System.out.println("mult = " + mult);
                System.out.println("resta = " + resta);

                listaNumeros.add(new int[]{suma, resta, divi, mult});

                System.out.println("Quieres volver a operar (1 SI, 2 NO)");
                opcion = sc.nextInt();
            } catch (ArithmeticException e) {
                System.out.println("No se puede dividir entre 0");
                opcion = 2;
            } catch (InputMismatchException e) {
                sc.next();
                System.out.println("Entrada invalida");
                opcion = 2;
            }
        } while (opcion == 1);

        int menu = 0;
        do {
            try {
                System.out.println("1. Mostrar resultados");
                System.out.println("2. Buscar resultados");
                System.out.println("3. Salir");
                menu = sc.nextInt();

                switch (menu) {
                    case 1:
                        if (listaNumeros.isEmpty()) {
                            System.out.println("No hay resultados");
                        } else {
                            for (int i = 0; i < listaNumeros.size(); i++) {
                                int[] r = listaNumeros.get(i);
                                System.out.println((i + 1) + ") suma=" + r[0] + " resta=" + r[1] +
                                        " divi=" + r[2] + " mult=" + r[3]);
                            }
                        }
                        break;

                    case 2:
                        if (listaNumeros.isEmpty()) {
                            System.out.println("No hay resultados");
                            break;
                        }

                        System.out.println("Introduce suma a buscar: ");
                        int bs = sc.nextInt();
                        System.out.println("Introduce resta a buscar: ");
                        int br = sc.nextInt();
                        System.out.println("Introduce divi a buscar: ");
                        int bd = sc.nextInt();
                        System.out.println("Introduce mult a buscar: ");
                        int bm = sc.nextInt();

                        int[] objetivo = new int[]{bs, br, bd, bm};
                        boolean encontrado = false;

                        for (int i = 0; i < listaNumeros.size(); i++) {
                            if (Arrays.equals(listaNumeros.get(i), objetivo)) {
                                System.out.println("Encontrado en posicion: " + (i + 1));
                                encontrado = true;
                            }
                        }

                        if (!encontrado) {
                            System.out.println("No encontrado");
                        }
                        break;

                    case 3 :{
                        System.out.println("Mostrando el ultimo conjunto de resultados: ");

                    }
                    case 4:{
                        break;
                    }

                    default:
                        System.out.println("Opcion invalida");
                        break;
                }
            } catch (InputMismatchException e) {
                sc.next();
                System.out.println("Entrada invalida");
            }
        } while (menu != 4);
    }
}
