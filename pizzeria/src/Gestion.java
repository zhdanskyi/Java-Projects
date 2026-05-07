import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Gestion {
    HashMap<String,Object[]> ingredientes;
    ArrayList<Object[]> pedido;


    //controller:
    public Gestion(){
        ingredientes = new HashMap<>();
        pedido = new ArrayList<>();
    }
    //anadir pedido:

    public void addPedido(String nombre,String tamanio,String ingredientes){
        int precioIncial = 0;
        switch (tamanio){
            case "s" ->{
                precioIncial +=5;
            }
            case "m"->{
                precioIncial+= 10;
            }
            case "xl"->{
                precioIncial += 15;
            }
        }
        switch (ingredientes){
            case "carne" ->{
                precioIncial+=3;
            }
            case "jamon"->{
                precioIncial+=4;
            }
            case "queso"->{
                precioIncial+=2;
            }
        }

        if (ingredientes!=null){
            for (String item:ingredientes){

            }
        }
    }







    }



