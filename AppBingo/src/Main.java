import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bingo bingo = new Bingo();
        bingo.Bingo();


        int opcion;
        do {
            System.out.println("Introduce tus numeros: ");
            System.out.println("Introduce");
            System.out.println();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> {

                }
                case 2->{

                }

            }
        } while (opcion != 5);
    }
}