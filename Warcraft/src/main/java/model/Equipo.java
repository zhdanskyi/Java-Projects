package model;

import java.util.ArrayList;

public class Equipo {
    private String nombre;
    private ArrayList<Personaje> miembros;

    //Constructores
    public Equipo(String nombre) {
        this.nombre = nombre;
        this.miembros = new ArrayList<>();
    }

    //Metodos

    public void agregar(Personaje p) {
        if (p == null)
            return;

        miembros.add(p);
    }

    public boolean todosMuertos() {
        for (Personaje p : miembros) {
            if (p.estaVivo())
                return false;

        }

        return true;
    }

    public void listar() {
        System.out.println("Equipo: " + nombre);
        if (miembros.isEmpty()) {
            System.out.println("  (Sin personajes)");
            return;
        }

        for (Personaje p : miembros) {
            System.out.println("  " + p.infoBasica());
        }

    }

    //Getter y Setter

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setMiembros(ArrayList<Personaje> miembros) {
        this.miembros = miembros;
    }
    public ArrayList<Personaje> getMiembros() {
        return miembros;
    }

    @Override
    public String toString() {
        return "Equipo{nombre='" + nombre + "', miembros=" + miembros.size() + "}";
    }
}
