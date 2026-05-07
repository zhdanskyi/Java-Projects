package model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Random;

public class Arquero extends Personaje {

    private int flechas;
    private int fuerza;
    private  Random RNG = new Random();

    public Arquero(String nombre, int vidaMax, int flechas, int fuerza) {
        super(nombre, vidaMax);
        this.flechas = Math.min(flechas, 4);
        this.fuerza = fuerza;
    }

    public boolean atacar(Personaje objetivo) {
        if (!estaVivo() || objetivo == null || !objetivo.estaVivo())
            return false;

        objetivo.recibirDanioPorcentaje(20);
        return true;
    }

    public boolean ataqueGrupal(List<Personaje> enemigos) {
        if (!estaVivo() || enemigos == null || enemigos.isEmpty())
            return false;

        if (flechas <= 0)
            return false;

        int ataques = Math.min(3, enemigos.size());
        for (int i = 0; i < ataques; i++) {
            Personaje objetivo = enemigos.get(RNG.nextInt(enemigos.size()));
            if (objetivo != null && objetivo.estaVivo()) {
                objetivo.recibirDanioPorcentaje(30);
            }
        }
        flechas--;
        return true;
    }

    //Getter y Setter
    public int getFlechas() {
        return flechas;
    }
    public void setFlechas(int flechas) {
        this.flechas = flechas;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    //Metodos Override
    @Override
    public String infoBasica() {
        return super.infoBasica() +
                " | Flechas: " + flechas +
                " | Fuerza: " + fuerza;
    }

    @Override
    public String getTipo() {
        return "Arquero";
    }
}
