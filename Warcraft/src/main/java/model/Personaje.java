package model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public abstract class Personaje {

    protected String nombre;
    protected int vidaMax;
    protected int vidaActual;
    protected Rango rango;
    //Constructores
    public Personaje(String nombre, int vidaMax) {
        this.nombre = nombre;
        this.vidaMax = vidaMax;
        this.vidaActual = vidaMax;
        this.rango = Rango.NOVATO;
    }
    //Comprobacion de si esta vivo el personaje
    public boolean estaVivo() {
        return vidaActual > 0;
    }
    //Porcentaje de dano recibido
    public void recibirDanioPorcentaje(int porcentaje) {
        if (porcentaje <= 0) return;
        int danio = (vidaActual * porcentaje) / 100;
        vidaActual = Math.max(0, vidaActual - danio);
    }

    public void curarAlMaximo() {
        vidaActual = vidaMax;
    }

    public abstract String getTipo();
    //Metodo
    public String infoBasica() {
        return getTipo() + " - " + nombre +
                " | Vida: " + vidaActual + "/" + vidaMax +
                " | Rango: " + rango;
    }
}
