package Ejercicios;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.Predicate;

public class Ejercicios {
    //size = tamano
    //add = anadir
    //set = cambia uno por otro(por elemento o poscion)
    //remove = eliminar en poscion, o elemento que le indique(pos y elemento)
    //get = obtener(poscion)
    //clear = vacia la lista
    //isEmpy = si esta vacia

    private ArrayList<Object[]> listaContactos;//nombre, apellido, edad;

    public Ejercicios() {//si no contiene void, es un CONSTRUCTOR
        listaContactos = new ArrayList<>();

        //anadir = solo si el correo no esta en la lista actualmente
        //listar
        //buscar
        //eliminar
        //ordenar por edad

    }

    //anadir:
    public void anadirContactos(Object[] contacto) {
        if (buscarContactoCorreo(contacto[1].toString()) == null) {
            System.out.println("Contacto anadido correctamente.");
            listaContactos.add(contacto);
        } else {
            System.out.println("Contacto no se puede agregar,duplicado");
        }

    }

    //listar:
    public void listarContactos() {
        if (listaContactos.isEmpty()) {
            System.out.println("La lista esta vacia!");
        } else {
            int contador = 0;
            for (Object[] contacto : listaContactos) {
                System.out.println("Imprimiendo contacto: " + contador);
                for (Object dato : contacto) {
                    System.out.println("\t" + dato);

                }
                contador++;
            }
        }
    }

    //buscar:
    public Object[] buscarContactoNombre(String nombre) {

        for (Object[] contacto : listaContactos) {
            if (nombre.equals(contacto[0])) ;
            {

            }
        }

        return null;


    }

    public Object[] buscarContactoCorreo(String correo) {

        for (Object[] contacto : listaContactos) {
            if (correo.equals(contacto[1])) ;
            {
                return contacto;

            }
        }

        return null;


    }

    public void eliminarObjeto(String correo) {
        if (listaContactos.remove(buscarContactoCorreo(correo))) {
            System.out.println("Borrado correctamente");
        } else {
            System.out.println("No se ha encontrado el contacto");
        }

    }

    public void eliminarObjetoPosicion(String correo) {
        for (int i = 0; i < listaContactos.size(); i++) {
            if (listaContactos.get(i)[1].equals(correo)) {
                listaContactos.remove(i);
                break;
            }

        }


    }

    public void eliminarNombre(String nombre) {

        listaContactos.removeIf(new Predicate<Object[]>() {
            @Override
            public boolean test(Object[] objects) {
                return nombre.equals(objects[0]);
            }
        });

    }

    public void vaciarLista() {
        listaContactos.clear();
    }

    public void ordenarLista(int edad){
        //ordenar lista:

        listaContactos.sort(new Comparator<Object[]>() {
            @Override
            public int compare(Object[] o1, Object[] o2) {
                if ((int)o1[3]> (int)o2[3]){
                    return 1;
                }else
                    return -1;

            }
        });

    }
}