package ExamenT4;

import java.util.ArrayList;
import java.util.Objects;

public class Garaje {
    private ArrayList<Object[]> garaje;

    //controller:
    public Garaje() {
        garaje = new ArrayList<>();

    }

    //anadir coche:
    public boolean anadirCoche(String marca, String modelo, int reparacion, String matricula) {
        //comprobar si ya existe la matricula:
        for (Object[] coche : garaje) {
            if (coche[2].equals(matricula)) {
                return false;//duplicado
            }
        }
        //anadimos el coche en el caso de que no haya duplicados:
        garaje.add(new Object[]{marca, modelo, reparacion, matricula});
        return true; //devolvemos el coche
    }
    //listar Coches:

    public void listarCoche() {
        //comprobamos si no esta vacio el garaje:

        if (garaje.isEmpty()) {
            System.out.println("No hay coches en el garaje");
        } else {
            int i = 1; //empezamos por la posicion 1
            for (Object[] coche : garaje) {
                System.out.println("Coche: " + i + "Marca: " + coche[0] + "Modelo: " + coche[1] + "Coste" + coche[2] + "Matricula: " + coche[3]);
                i++;
            }
        }
    }

    // buscar coche por matricula:
    public Object[] buscarCoche(String matricula) {
        for (Object[] coche:garaje){
            if (coche[3].equals(matricula)){
                return coche;
            }
        }
        return null;

    }
    //eliminar coche:
    public boolean eliminarCoche(String matricula){

        for (int i = 0; i < garaje.size(); i++) {
            if (garaje.get(i)[2].equals(matricula)){
                garaje.remove(i);
                    return  true;
            }
        }
        return false;
    }

}
