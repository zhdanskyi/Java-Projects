package model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter // implementacion de Getter y Setter de lombok,porque el de Java no me Deja
public class Clerigo extends Personaje {

    //Constructor
    public Clerigo(String nombre, int vidaMax) {
        super(nombre, vidaMax);
    }
    //Metodos
    public boolean curarPersonaje(Personaje objetivo) {
        if (!estaVivo() || objetivo == null || !objetivo.estaVivo()) return false;
        objetivo.curarAlMaximo();
        return true;
    }

    public String infoEquipo(List<Personaje> equipo) {
        if (equipo == null || equipo.isEmpty()) return "Equipo vacío.";
        StringBuilder sb = new StringBuilder();
        for (Personaje p : equipo) {
            if (p != null) {
                sb.append(p.infoBasica()).append("\n");
            }
        }
        return sb.toString();
    }

    //Override
    @Override
    public String getTipo() {

        return "Clerigo";
    }
}
