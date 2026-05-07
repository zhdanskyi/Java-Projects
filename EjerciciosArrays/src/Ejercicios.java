import java.util.Arrays;
import java.util.Scanner;

public class Ejercicios {
    private Scanner sc = new Scanner(System.in);

    public void Arrays() {
        //Array de 10 numeros con indices
        System.out.println("Introduce los 10 numeros: ");
        //array para guardar numeros:

        int[] numerosArray = new int[10];

        //guardar numeros del user en array:

        for (int i = 0; i < numerosArray.length; i++) {
            numerosArray[i] = sc.nextInt();
        }
        //salida de los numeros del user:
        for (int i = 0; i < numerosArray.length; i++) {
            System.out.println("[" + i + "] : " + numerosArray[i]);

        }
    }

    public void Arrays1() {
        //creacion de array de tamano de 30;
        int[] numerosAleatorios = new int[30];
        int suma = 0;


        for (int i = 0; i < numerosAleatorios.length; i++) {
            numerosAleatorios[i] = (int) (Math.random() * 10);
            suma += numerosAleatorios[i];


        }
        double media = (double) suma / numerosAleatorios.length;


        System.out.println("Puntos : " + numerosAleatorios.length);
        System.out.println("Valores: ");
        for (int item : numerosAleatorios) {
            System.out.print(item + " ");

        }
        System.out.println();
        System.out.println("Media: " + media);

    }

    public void Arrasy2() {
        System.out.println("Introduce los 10 numeros: ");
        int[] numeros = new int[10];


        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = sc.nextInt();
        }
        System.out.println("Orden normal: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");

        }
        System.out.println();

        // orden inverso:
        System.out.println("Orden inverso: ");
        for (int i = numeros.length - 1; i >= 0; i--) {
            System.out.print(numeros[i] + " ");

        }
        System.out.println();

    }

    public void Arrays4() {
        int[] numerosEnteros = new int[20];
        int[] numerosCuadrado = new int[20];
        int[] numerosCubo = new int[20];


        for (int i = 0; i < numerosEnteros.length; i++) {
            numerosEnteros[i] = (int) (Math.random() * 101);

            numerosCuadrado[i] = numerosEnteros[i] * numerosEnteros[i];
            numerosCubo[i] = numerosEnteros[i] * numerosEnteros[i] * numerosEnteros[i];

        }

        for (int i = 0; i < numerosEnteros.length; i++) {
            System.out.println(numerosEnteros[i] + " = Enteros  " + numerosCuadrado[i] + " = Cuadrado  " + numerosCubo[i] + " = Cubo  ");

        }
    }

    public void Arrays5() {
        int[] numeros = new int[8];
        System.out.println("Introduce los numeros: ");
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = sc.nextInt();
        }

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 1) {
                System.out.println(numeros[i] + " impar");
            } else if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i] + " par");

            }
        }
    }

    public void Array6() {
        int[] numeros = new int[20];

        int modificaciones = 0;


        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 30);
            if (numeros[i] == 6) {
                numeros[i] = 8;
                modificaciones++;
            } else if (numeros[i] == 7) {
                numeros[i] = 15;
                modificaciones++;
            } else if (numeros[i] == 20) {
                numeros[i] = 20;
                modificaciones++;
            }
            if (numeros[i] % 2 == 0) {
                numeros[i] = -1;
                modificaciones++;

            }
        }
        System.out.println("Array final: " + Arrays.toString(numeros));
        System.out.println("Modificaciones realizadas: " + modificaciones);
    }

    public void Arrays7() {
        System.out.println("Intoruce las palabras: ");
        String[] palabras = new String[10];


        int numeroLetas = 0;
        int totalLetras = 0;

        int opcion;
        for (int i = 0; i < palabras.length; i++) {
            palabras[i] = sc.next();
        }


        do {
            System.out.println("1.Ver todas las palabras");
            System.out.println("2.Obtener palabras al azar");
            System.out.println("3.Ver numero total de letras entre palabras");
            System.out.println("4.Ver media de letras");
            System.out.println("5.Ver palabras con menos letras");
            System.out.println("6.Ver palabras con mas letras");
            System.out.println("7.Salir");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.println("Las palabras son: " + Arrays.toString(palabras));
                    break;
                }
                case 2 -> {
                    for (int i = 0; i < palabras.length; i++) {
                        int indiceAzar = (int) (Math.random() * palabras.length);
                        String palabraAzar = palabras[indiceAzar];
                        System.out.println("Palabra en azar: " + palabraAzar);
                        break;
                    }
                }
                case 3 -> {

                    for (String item : palabras) {
                        totalLetras += item.length();

                    }
                    System.out.println("Numero de letras: " + totalLetras);
                }
                case 4 -> {
                    int suma = 0;
                    for (String item : palabras) {
                        suma += item.length();

                    }
                    double media1 = (double) suma / palabras.length;
                    System.out.println("La media de palabras es: " + media1);

                }
                case 5 -> {
                    String palabraCorta = palabras[0];
                    for (String item : palabras) {
                        if (palabras.length < palabraCorta.length()) {
                            palabraCorta = item;
                        }
                    }
                    System.out.println("Palabra mas corta: " + palabraCorta);
                }
                case 6 -> {
                    String palabraLarga = palabras[0];
                    for (String item : palabras) {
                        if (palabras.length > palabraLarga.length()) {
                            palabraLarga = item;
                        }
                    }
                    System.out.println("Palabra mas larga es: " + palabraLarga);
                }
                case 7 -> {

                }
            }
        } while (opcion != 7);

    }

    public void MultiplicarArray() {
        int[] numeros = new int[5];


        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Introduce elemento del array: ");
            numeros[i] = sc.nextInt();
        }
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = numeros[i] * 2;

        }

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Elemento:" + (i + 1) + " ahora vale: " + numeros[i]);

        }
        int suma = 0;
        double media = 0;
        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
            media = (double) suma / numeros.length;
        }
        System.out.println("La suma de los numeros es: " + suma);
        System.out.println("La media de los numeros es: " + media);


    }

    public void menorArray() {
        System.out.println("Introduce la longitud del array: ");
        int longitud = sc.nextInt();
        int[] numeros = new int[longitud];

        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("Intorduce el elemento: %d : ", (i + 1));
            numeros[i] = sc.nextInt();
        }

        int mayor = numeros[0];
        int menor = numeros[0];
        for (int i = 0; i < numeros.length; i++) {
            if (mayor < numeros[i]) {
                mayor = numeros[i];
            }
        }
        for (int i = 0; i < numeros.length; i++) {
            if (menor > numeros.length) {
                menor = numeros[i];
            }
        }
        System.out.println("El numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);


    }

    public void sumaArrays() {
        System.out.println("Introduce la longitud de arrays: ");
        //primer array:
        int longitud = sc.nextInt();
        int[] array1 = new int[longitud];
        int[] arraySuma = new int[longitud];
        int suma = 0;
        int resultado = 0;

        for (int i = 0; i < array1.length; i++) {
            array1[i] = (int) (Math.random() * 20);

        }
        System.out.println("Rellenado el primer array con numeros: " + Arrays.toString(array1));
        //segundo array:
        int[] array2 = new int[longitud];
        for (int i = 0; i < array2.length; i++) {
            array2[i] = (int) (Math.random() * 20);

        }
        System.out.println("Rellenado segundo array con numeros: " + Arrays.toString(array2));
        for (int i = 0; i < arraySuma.length; i++) {
            arraySuma[i] = array1[i] + array2[i];
            System.out.printf("Posición %d: %d + %d = %d%n",
                    i, array1[i], array2[i], arraySuma[i]);
        }

        System.out.println("Array suma: " + Arrays.toString(arraySuma));

    }

    public void posicionesArray() {
        System.out.println("Introduce al longitud de tu array: ");
        int longitud = sc.nextInt();
        int[] array = new int[longitud];


        for (int i = 0; i < array.length; i++) {
            System.out.printf("Elemento: %d: ", +(i + 1));
            array[i] = sc.nextInt();
        }
        int aux = array[array.length - 1];
        System.out.println("Array original: " + Arrays.toString(array));

        for (int i =  array.length -1 ;i > 0; i--) {
            array[i] = array[i - 1];
        }

        array[0] = aux;
        System.out.println("Array derecha: " + Arrays.toString(array));

        for (int i = 0;i < array.length -1 ; i++) {
            array[i] = array[i + 1];

        }
        array[array.length -1 ] = aux;
        System.out.println("Array izquierda: "+Arrays.toString(array));



    }


}






