import java.sql.SQLOutput;
import java.util.Comparator;
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicios {
    int[] temperaturas;
    private String[] amigos;

    public void Ejercicio1() {
        //COLLECIONES ESTATICAS = ArrayList no se cambia el numero de los huecos,se elige por posicion y se ejecuta
        // por el contednido


        //los tipos de datos primitivos sin declaralos en [],se podnra el dato mas primitivo del tipo de dato
        //int[] numero = new int[4]
        // =[0][0][0][0]
        int[] numeros = {2, 3, 4, 3, 7, 8, 9};

        numeros[2] = 10;
        numeros[3] = 14;

        System.out.println("el primer elemnto : " + numeros[0]);
        System.out.println("Numero de elementos:" + numeros.length);// CUANTOS ELEMENTOS HAY);


        int[][] numeros2 = new int[2][1];

        //acender a traves de for

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("El elemento en la posicion 0 es: " + i + "es" + numeros[i]);

        }

        for (int item : numeros) {
            /*if (item == 10){

                item = 100;

            }
             */
            System.out.println("El lemento recorrido: " + item);

        }
        //pos fil

        //introducir dato a arrya

        //numeros[2] = 80;cambia el valor en la POSICION 2.
        //acceder al dato =
        // numeros[posicion] = numeros[1] > 3;
        //Acceso al tamano = numeros.length(longitud del  ArrayList) = (4 - 1);
        //


    }

    public void Ejercicio2() {

        int[] numeros = {1, 10, 20, 30, 30, 40, 50, 60, 70, 80, 90, 100};
        //70 buscar si en un arrray el numero 70 esta presente
        //en caso de no estar se mostrara un mensaje indicando que no esta
        //en caso de si esta se mostrara un mensaje inidcando que si esta
        //7
        boolean acierto = false;


        /*for (int i = 0; i < numeros.length - 1; i++) {
            if (numeros[i]==70){
                System.out.println("El 70 esta en "+i);
            }
            acierto = true;
        }
        if (!acierto){
            System.out.println("No esta");
        }

         */

        //BUSQUEDA = for each
        //MODIFICAR

        if (estaElemento(10, numeros)) {
            System.out.println("El numero esta");
        } else {
            System.out.println("El numero no esta");
        }


    }

    public boolean estaElemento(int numeroBuscar, int[] arrayBuscar) {

        for (int item : arrayBuscar) {
            if (item == numeroBuscar) {
                return true;


            }

        }
        return false;


        //pedir al usuario cuantas temperaturas v a aintroducir(10)
        //Pido las 10 temperaturas y las guardo
        //sacar menu que diga, que quieres hacer 1. sacar temperatura maxima. 2 sacar temperatura men,3 media, contar cuantas temperaturas> cuantas temperaturas de 23 grados = 5 veces
        // 5. listar todas las temperatytas

    }

    public void ejercicioTemperaturas() {
        Scanner scanner = new Scanner(System.in);
        // pedir al usuario cuantas temperaturas va a introducir. 10
        System.out.println("Cuantas temperaturas vas a introducir");
        int numeroTemperaturas = scanner.nextInt();
        temperaturas = new int[numeroTemperaturas];
        // Pido las 10 temperaturas y las guardo
        for (int i = 0; i < numeroTemperaturas; i++) {
            System.out.println("Introduce temperatura");
            int temperatura;
            do {
                temperatura = scanner.nextInt();
                if (temperatura < 0) {
                    System.out.println("Temperatura incorrecta, vuelve a introducir");
                }
            } while (temperatura < 0);

            temperaturas[i] = temperatura;
        }

        // Arrays.sort(temperaturas);

        int max = temperaturas[0], min = temperaturas[0];
        for (int item : temperaturas) {
            if (item > max) {
                max = item;
            }
            if (item < min) {
                min = item;
            }
        }

        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] < min) {
                min = temperaturas[i];
            }
            if (temperaturas[i] > max) {
                max = temperaturas[i];
            }
        }


        int opcionSwitch = 1;
        System.out.println("Que operacion quieres hacer: ");

        switch (opcionSwitch) {
            case 1 -> {
                System.out.println("1.Sacar temperatura maxima" + max);

            }
            case 2 -> {
                System.out.println("2.Sacar temperatura minima" + min);
            }
            case 3 -> {
                System.out.println("3.Sacar la media" + min);
            }


        }


    }

    public void Arrays() {
        int[] lista1 = {1, 2, 3, 4, 5};

        int opcion = 1;


    }

    public void rotacionPares() {
        int[] numeros = {1, 2, 3, 4, 5};
        for (int i = 0; i < numeros.length; i += i) {
            int aux = numeros[i];
            numeros[i + 1] = aux;
        }


        //amigo invisible
        //el programa pide cuantos amigos entran en la bolsa
        //si me dicen amigos impares ,vuelvo a pedir numeros
        //hasta que no me digas un par no continuo
        //10
        //pide los nombres de los x migos
        //no pued oponer dos nombres iguales
        //si meto un nombre igual me pide nuevamente el nombre
        //se realiza el sorteo
        //hacer parejas y las muestra
        //no se puede repetir el nombre


        // Que quieres hacer
        //  1. Sacar temperatura max
        //  2. Sacar temperatura min
        //  3. Sacar temperatura media
        //  4. Contar cuantas temperaturas-> 23 -> 5veces 23
        //  5- Listar todas las temperaturas

        // NO SE PUEDEN METER TEMPERATURAS NEGATIVAS.
        //  En caso de introducir una temperatura negativa volvera
        //  a pedirla
    }


    public void amigoInvisible() {
        Scanner sc = new Scanner(System.in);
        int numAmigos;

        do {
            System.out.print("Introduce el número de amigos (debe ser par): ");
            numAmigos = sc.nextInt();
            sc.nextLine();
            if (numAmigos % 2 != 0) {
                System.out.println("Número impar. Inténtalo otra vez.");
            }
        } while (numAmigos % 2 != 0);

        amigos = new String[numAmigos];

        for (int i = 0; i < numAmigos; i++) {
            String nombre;
            do {
                System.out.print("Introduce el nombre del amigo " + (i + 1) + ": ");
                nombre = sc.nextLine().trim();
                if (estaNombre(nombre)) {
                    System.out.println("Ese nombre ya existe. .");
                }
            } while (estaNombre(nombre));
            amigos[i] = nombre;
        }

        mostrarAmigos();
    }

    public void mostrarAmigos() {
        System.out.println("\nLista de amigos:");
        for (String item : amigos) {
            System.out.println(item);
        }
    }

    private boolean estaNombre(String nombre) {
        for (String item : amigos) {
            if (item != null && item.equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }



    public void sorteo(){

        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < amigos.length/2; i++) {
            int aleatorioP1;
            int aleatorioP2;
            String participante1;
            String participante2;
            do {
                aleatorioP1 = (int) (Math.random()* amigos.length);
                participante1 = amigos[aleatorioP1];
                amigos[aleatorioP1] = null;
            }while (participante1 == null);
            amigos[aleatorioP1] = null;

            do {
                aleatorioP2 = (int) (Math.random()* amigos.length);
                participante2 = amigos[aleatorioP2];
            }while(participante2 == null);
            amigos[aleatorioP2] = null;

            System.out.println(participante1);
            System.out.println(participante2);





        }




    }


}


