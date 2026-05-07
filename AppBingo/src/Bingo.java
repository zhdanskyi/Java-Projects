import java.util.ArrayList;
import java.util.Arrays;

public class Bingo {
    private int[][] carton = new int[5][5];
    public void Bingo(){
        //Crecion de carton
    }



        //llenamos el carton con numeros aleatorios:
    public Bingo(){
        for (int i = 0; i < carton.length; i++) {
            for (int j = 0; j < carton.length; j++) {
                carton[i][j] = (int)(Math.random()*76)+1;

            }
        }
    }



    //que no se repitan numeros:
    public void repeticionNumeros(int filas,int columnas){


        ArrayList<Integer> numeros = new ArrayList<Integer>();

        for (int i = 0; i < carton.length i++) {
            for (int i:numeros){
                if (numeros == carton){
                    return false;
                }
            }

        }




    }

}
