import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.regex.MatchResult;

public class GarajeController {
    private HashMap<String, Object[]> garaje;

    //matricula , marca, modelo, cv , precio
    //  0           1       2     3     4
    public GarajeController() {
        garaje = new HashMap<>();
    }

    //anadir coches
    public void anandirCoche(Object[] coche) {
        if (garaje.putIfAbsent(coche[0].toString(), coche) == null) {

            System.out.println("El coche ya esta en la lista");
        } else {
            garaje.put(coche[0].toString(), coche);
        }

    }

    public void obtenerTamanio() {


    }
    //buscar coches

    //listar coches
    public void listarCoches() {
        Set<String> claves = garaje.keySet();
        for (String key : claves) {
            System.out.println("");
        }
    }

    //eliminar coches
    public void eliminarCoche(String matricula) {
        if (garaje.remove(matricula) == null) ;
        System.out.println("No se puede borrar el coche, no esta en la lista");
    }

    public void buscarCoche(String matricula) {
        Object[] cocheBuscado = garaje.get(matricula);
        if (cocheBuscado == null) {

        } else {

        }
    }

    public void busquedaPErsonalizada(int precio, int cv) {


        Set<String> keys = garaje.keySet();
        for (String item:keys){
            Object[] coche = garaje.get(item);
            if ((int)coche[4]<20000 && (int)coche[3]>100){


            }
        }

    }

}



