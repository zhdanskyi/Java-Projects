import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("introduzca los numeros");
        int[] array=new int[10];
        for (int i = 0; i < array.length; i++) {
            int numeros= sc.nextByte();
            array[i]=numeros;
        }
        int ultimo=array[array.length-1];
        int primero=array[0];
        for (int i=0;i<array.length;i++){
            if (array[i]==0){
                array[i]=i+1;
                array[i+1]=array[i];
            }

        }
        array[0]=ultimo;
        array[array.length-1]=0;
        for (int i=0;i<array.length;i++){
            System.out.print(array[i]);
        }
    }
}