package Agenda;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Agenda {
    ArrayList<Object[]> agenda;

    //controller:

    public Agenda() {
        agenda = new ArrayList<>();
    }
    //agregar persona:

    public boolean anadirPersona(String nombre, String apellido, int telefono, String dni) {

        //comprobamos si ya existe persona:
        for (Object[] persona : agenda) {
            if (persona[3].equals(dni)) {
                return false;//duplicado
            }
        }
        agenda.add(new Object[]{nombre, apellido, telefono, dni});
        return true;
    }
    //buscar persona por DNI:

    public Object[] buscarPersona(String dni) {
        for (Object[] persona : agenda) {
            if (persona[3].equals(dni)) {
                return persona;
            }
        }
        return null;

    }

    //borrar persona:
    public boolean borrarPersona(String dni) {
        for (int i = 0; i < agenda.size(); i++) {
            if (agenda.get(i)[2].equals(dni)) {
                agenda.remove(i);
                return true;

            }

        }
        return false;
    }
}




