package model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

public class Mago extends Personaje {

    private EspecialidadMagia especialidad;
    private int conjurosRestantes = 4;
    //Contructores

    public Mago(String nombre, int vidaMax, EspecialidadMagia especialidad) {
        super(nombre, vidaMax);
        this.especialidad = especialidad;
    }

    public boolean puedeLanzar() {
        return conjurosRestantes > 0 && estaVivo();
    }

    public boolean curarPersonaje(Personaje objetivo) {
        if (!estaVivo() || objetivo == null || !objetivo.estaVivo())
            return false;

        objetivo.curarAlMaximo();
        return true;
    }

    public boolean conjuroSanacionEquipo(List<Personaje> equipo) {
        if (!puedeLanzar()) return false;
        if (equipo == null || equipo.isEmpty()) return false;

        for (Personaje p : equipo) {
            if (p != null && p.estaVivo()) {
                p.curarAlMaximo();
            }
        }
        conjurosRestantes--;
        return true;
    }

    public boolean lanzarHechizoEquipoContrario(List<Personaje> enemigos) {
        if (!puedeLanzar()) return false;
        if (enemigos == null || enemigos.isEmpty()) return false;

        for (Personaje p : enemigos) {
            if (p != null && p.estaVivo()) {
                p.recibirDanioPorcentaje(25);
            }
        }
        conjurosRestantes--;
        return true;
    }
    //MEtodos override
    @Override
    public String getTipo() {
        return "Mago";
    }

    @Override
    public String infoBasica() {
        return super.infoBasica() +
                " | Esp: " + especialidad +
                " | Conjuros: " + conjurosRestantes;
    }
    //Getter y Setter

    public EspecialidadMagia getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(EspecialidadMagia especialidad) {
        this.especialidad = especialidad;
    }

    public int getConjurosRestantes() {
        return conjurosRestantes;
    }

    public void setConjurosRestantes(int conjurosRestantes) {
        this.conjurosRestantes = conjurosRestantes;
    }
}
