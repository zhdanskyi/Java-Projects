package Gestion;

import java.util.Formattable;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

public class Garaje {
    HashMap<String, Object[]> garaje;

    //controller:

    public Garaje(){
        garaje = new HashMap<>();
    }
    //anadir coche:

    public void anadirCoche(Object coche){
        //PUTIFABSENT
        //comprobamos si el coche esta en la lista:
        if (garaje.putIfAbsent(coche[0].toString(),coche)==null){
            System.out.println("El coche se ha guardado c orrectamente");
        }else {
            System.out.println("El coche no se ha podido guardar");

        }

    }
    // buscar coche:

    public void buscarCoche(String matricula){
        //OBJECT
        Object[] coche = garaje.get(matricula);
            if (coche==null){
                System.out.println("El coche con la matricula inidcada no esta en la lista");
            }else{
                System.out.println("Los datos del coche son: ");
                for (Object item:coche){
                    System.out.println("\t"+item);


                }
            }
    }
    //listar coche:

    public void listarCoche(){
        //SET
        Set<String> key =garaje.keySet();
            if (key.isEmpty()){
                System.out.println("E garaje esta vacio");
            }else {
                for (String item:key){
                    buscarCoche(item);
                }
            }


    }

}
