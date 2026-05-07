package Garaje;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

public class Garaje {
    private HashMap<String, Object[]> garaje;

    //1crear un hasmap  llamado cohes
    //2crear un controller con el nnombre de la clase
    //3anadir coche
    //4obtener tamano
    //5listar coches
    //6Busqueda Personalizada
    //7buscar coche
    //8eliminar coche
    public Garaje() {
        garaje = new HashMap<>();

        //matricula, marca, modelo, cv, precio;
        // 0str     1str      2str   3int  4double

        //anadiremos coche por : MATRICULA
    }
    //andir coche al hashmap:

    public void anadirCoche(Object[] coche) {
        //comprobar si coche esta en la lista:
        if (garaje.putIfAbsent(coche[0].toString(), coche) == null) {
            System.out.println("No se puede anadir coche, ya esta en la lista.");
        } else {
            System.out.println("Coche anadido correctamente!");
        }

    }
    public void obtenerTamano(){
        if (!garaje.isEmpty()){
            System.out.println("La lista esta vacia");
        }else {
            System.out.println("El tamano de la list a actual es: "+garaje.size());
        }
    }

    public void buscarCoche(String matricula){
        Object[] cocheBuscado = garaje.get(matricula);
        if (cocheBuscado==null){
            System.out.println("El coche no esta en la lista");

        } else{
            System.out.println("Coche encontrado correctamnete!Imprimiendo los datos");
            for (Object item: cocheBuscado){
                System.out.println("\t"+item);
            }
        }

    }
    public void listarCoches(){

        Set<String> claves = garaje.keySet();
        for (String key:claves){
            buscarCoche(key);
        }



    }



}




