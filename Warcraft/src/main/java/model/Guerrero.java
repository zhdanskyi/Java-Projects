package model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

public class Guerrero extends Personaje {

    private int fuerzaBase;
    private int potenciador; // 0..2
    //Contructores
    public Guerrero(String nombre, int vidaMax, int fuerzaBase, int potenciador) {
        super(nombre, vidaMax);
        this.fuerzaBase = fuerzaBase;
        this.potenciador = Math.min(potenciador, 2);
    }

    public int getFuerzaTotal() {
        return fuerzaBase + 2 * potenciador;
    }

    public boolean atacar(Personaje objetivo) {
        if (!estaVivo() || objetivo == null || !objetivo.estaVivo())
            return false;

        objetivo.recibirDanioPorcentaje(50);

        return true;
    }

    public boolean ataqueMortal(List<Personaje> enemigos) {
        if (!estaVivo() || enemigos == null || enemigos.isEmpty())
            return false;

        if (potenciador <= 0)
            return false;

        for (Personaje p : enemigos) {
            if (p != null && p.estaVivo()) {
                p.recibirDanioPorcentaje(50);
            }
        }
        potenciador--;
        return true;
    }
    //Metodos override
    @Override
    public String infoBasica() {
        return super.infoBasica() +
                " | FuerzaBase: " + fuerzaBase +
                " | Potenciador: " + potenciador +
                " | FuerzaTotal: " + getFuerzaTotal();
    }

    @Override
    public String getTipo() {
        return "Guerrero";
    }

    //Getter y Setter

    public int getFuerzaBase() {
        return fuerzaBase;
    }

    public void setFuerzaBase(int fuerzaBase) {
        this.fuerzaBase = fuerzaBase;
    }

    public int getPotenciador() {
        return potenciador;
    }

    public void setPotenciador(int potenciador) {
        this.potenciador = potenciador;
    }
}
