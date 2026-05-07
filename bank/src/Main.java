import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Вот твій бану підарас");
        System.out.println("Питання будуть? : ");
        String str = sc.nextLine();

        if (str.equals("та")){
            System.out.println("Пізда");
        }else{
            System.out.println("З вас 10 літрон");
        }


        System.out.println("Напишіть свій баланс :");
        int balance = sc.nextInt();

        if (balance <=100){
            System.out.println("АХАХА лох бомжара");

        }else{
            System.out.println("Ладно,кассу маєщ давай продовжимо");
        }

        System.out.println("Вибери варік(1,2,1488): ");
        int choice = sc.nextInt();


        switch (choice){
            case 1 ->{
                System.out.println("Ти без касси, лох піздуй на стройку");

            }
            case 2 ->{
                System.out.println("Шо 2?ти єблан?");

            }
            case 1488 ->{
                System.out.println("О супер молодець проходиш далі");

            }
        }

        System.out.println("Давай глянем чи ти даун,скільки буде 2 + 5564?: ");
        int result = sc.nextInt();

        if (result == 7){
            System.out.println("Ти шо далбайоб?");
        }else{
            System.out.println("Правильно!");}
        int oleh_pidopr = 1;




        System.out.println("OLehj piudradfras" );

        if(oleh_pidop > 0){
            System.out.println("Pishov nahui!!!!!");
        }






    }
}