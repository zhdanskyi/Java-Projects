package Model;

import java.util.ArrayList;

public class Agenda {
    private String nombre, apellido, dni;
    private int numero;

    private ArrayList<Persona> agenda;


    public Agenda() {
        agenda = new ArrayList<>();
    }

    //anadir persona
    public void agregarPersona(Persona p) {
        agenda.add(p);
        System.out.println("Persona anadida con exito.");
    }


    //add persona
    public void borrarPorDni(String dni) {
        for (int i = 0; i < agenda.size(); i++) {
            if (agenda.get(i).getDni().equals(dni)) {
                agenda.remove(i);
                System.out.println("Persona eliminada.");
                return;
            }
        }
        System.out.println("No hay personas con el DNI indicado");
    }

    public Persona buscarPersona(String dni) {
        for (Persona p : agenda) {
            if (p.getDni().equals(dni)) {
                return p;
            }
        }
        return null;
    }

    public void listarPersonas() {
        if (agenda.isEmpty()) {
            System.out.println("No hay personas registradas");
        } else {
            agenda.forEach(System.out::println);
        }
    }

    //listar
    public void listar() {
        if (agenda.isEmpty()) {
            System.out.println("La agenda está vacia.");
            return;
        }

        System.out.println("Lista de personas:");
        for (Persona p : agenda) {
            System.out.println(p);
        }
    }

}