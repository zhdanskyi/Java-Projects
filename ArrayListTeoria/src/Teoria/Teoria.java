package Teoria;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Teoria {
    public void ArrayList(){

        ArrayList<Integer> numeros  = new ArrayList<Integer>();
        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(2,6);

        ArrayList<String> coches = new ArrayList<String>();
        coches.add("Volvo");
        coches.add("BMW");
        coches.add("Adudi");
        //anadir elemento:
        coches.add(0,"Mercedes");


        System.out.println("Numeros: "+numeros);
        System.out.println("Coches: "+coches);

                    //METODOS:

        coches.get(3);//acceso a list por poscion
        numeros.get(1);//acceso a list por poscion
        //Eliminar objeto:

        numeros.remove(0);//se elimina elemento por poscion
        coches.remove(3);//se elimina por posicion
        //Tamano del array:

        coches.size();//da el tamano
        numeros.size();//da el tamano
        //anadir elemento:
        coches.set(2,"Bentley");
        numeros.set(2,9);


        //salida del array(imprimir)

        for (int i:numeros){
            System.out.println(i);
        }

        for (String i:coches){
            System.out.println(i);
        }

        //sortear elementos:
        Collections.sort(numeros);
        for (int item :numeros){
            System.out.println(item);
        }

        ArrayList lista = new ArrayList();
                                    //0  1  2  3        4      5
        lista.add(0,1);//1, 2, 3, 1 ,coches ,3.0
        lista.add(1,2);
        lista.add(2,3);
        lista.add(new Object[]{1,"Coches",3.0});

        for (Object item:lista){
            System.out.println(item);
        }

        System.out.println("Procedemos a sacar los datos del array de la ultima posiciom");
        Object[] temporal = (Object[])lista.getLast();

        for (Object item: temporal){
            System.out.println(item);
        }

        temporal[0] = 999;

        for (Object item: (Object[])lista.getLast()){
            System.out.println(item);

        }

        //HashMap









    }
}
