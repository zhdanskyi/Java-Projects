import javax.imageio.ImageTranscoder;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

public class Garaje {
    private HashMap<String, Object[]> garaje;

    //controller:
    public Garaje() {
        garaje = new HashMap<>();

    }
    //anadir coche:

    public void anadirCoche(Object[] coche) {
        //comprobamos si no hay duplicados en la lista:
        if (garaje.putIfAbsent(coche[0].toString(), coche) == null) {
            System.out.println("El coche se ha guardado correctamnete");
        } else {
            System.out.println("El coche no se ha poddio guardar.");
        }
    }
    public void buscarCoche(String matricula){
        Object[] coche = garaje.get(matricula);
        if (coche==null){
            System.out.println("El coche con la matricula indicada no esta en la lista");
        }else {
            System.out.println("Los datos del coche son: ");
            for (Object item:coche){
                System.out.println("\t"+item);
            }
        }
    }
    //listar coche:

    public void listarCoche() {
        Set<String> key  = garaje.keySet();
        if (key.isEmpty()) {
            System.out.println("El garaje esta vacio");
            return;

        } else {
            for (String item : key) {
               buscarCoche(item);

            }
        }

    }
    public void mostrarCostes(String matriucla){
        Object[] coche = garaje.get(matriucla);
        if (coche==null){
            System.out.println("El coche no essta en el garaje");
        }else{
            System.out.println("El coche con matricula: "+ coche[0] + "Con coste de reparacion:" + coche[3]);
        }
    }
    //eliminar coche:
    public void eliminarCoche(String matricula){
        if (garaje.remove(matricula)!=null){
            System.out.println("El coche se ha eliminado correctamnete");
        }else {
            System.out.println("El coche no existe en el garaje");
        }
    }
    public void vaciar(){
        garaje.clear();
        listarCoche();
    }


}





