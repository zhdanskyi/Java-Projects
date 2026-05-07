import java.util.ArrayList;
import java.util.Scanner;

public class Operaciones {
    Scanner sc = new Scanner(System.in);

    private ArrayList<int[]> resultados;

    public Operaciones(){
        resultados = new ArrayList<>();
    }
    public void agregarResultados(int[] resultados){
        this.resultados.add(resultados);
    }

    public int sumar(int a,int b){
     return a+b;
    }
    public int resta(int a,int b){
        int resta = 0;
        try{
            resta = a - b;
            if (resta<0){
                throw new ResultadoException("El resultado de la operacion es negativo"+resta);
            }
        } catch (ResultadoException e){
            resta = 0;
            System.out.println(e.getMessage());
        }
        return a-b;
    }
    public int mult(int a,int b){
        return a*b;
    }
    public int divi(int a,int b)throws ArithmeticException{
        return a/b;

    }

}
//poner a cada metodo lo que puede fallar TODO *THROW* metodo() throw Exception{funcionamiento}


