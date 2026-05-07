package Ejercicio2;

import java.util.ArrayList;

public class Ejercicio2 {

    private ArrayList<Object[]> garaje;

    public Ejercicio2() {
        garaje = new ArrayList<>();
    }

    // Añadir coche
    public boolean anadirCoche(String marca, String modelo, String matricula, int reparacion) {
        // Comprobar si ya existe matrícula
        for (Object[] coche : garaje) {
            if (coche[2].equals(matricula)) {
                return false; // duplicado
            }
        }
        garaje.add(new Object[]{marca, modelo, matricula, reparacion});
        return true;
    }

    // Listar coches
    public void listarCoches() {
        if (garaje.isEmpty()) {
            System.out.println("No hay coches en el garaje.");
        } else {
            int i = 1;
            for (Object[] coche : garaje) {
                System.out.println("Coche " + i + ": Marca=" + coche[0] + ", Modelo=" + coche[1] +
                        ", Matrícula=" + coche[2] + ", Coste=" + coche[3] + "€");
                i++;
            }
        }
    }

    // Buscar coche por matrícula
    public Object[] buscarCoche(String matricula) {
        for (Object[] coche : garaje) {
            if (coche[2].equals(matricula)) {
                return coche;
            }
        }
        return null;
    }

    // Mostrar coste total
    public int costeTotal() {
        int total = 0;
        for (Object[] coche : garaje) {
            total += (int) coche[3];
        }
        return total;
    }

    // Eliminar coche por matrícula
    public boolean eliminarCoche(String matricula) {
        for (int i = 0; i < garaje.size(); i++) {
            if (garaje.get(i)[2].equals(matricula)) {
                garaje.remove(i);
                return true;
            }
        }
        return false;
    }

    // Vaciar garaje
    public void vaciarGaraje() {
        garaje.clear();
    }
}