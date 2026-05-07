package Ejercicio4;

import javax.lang.model.type.MirroredTypeException;

public class Agenda {
    private Object[][] listaContactos;


    public void lista() {
        int[][] listaContactos = new int[3][3];
    }

    public void agregarContactos(String nombre, int telefono, String correo) {
        Object[] contactoBuscado = estaContacto(nombre);


    }

    public Object[] estaContacto(String nombre) {
        for (Object[] item : listaContactos) {
            if (item[0] != null && item[0].equals(nombre)) {
                return item;
            }
        }

        return estaContacto(nombre);
    }


}
