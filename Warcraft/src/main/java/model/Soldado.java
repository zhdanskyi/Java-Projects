package model;
import lombok.Data;
import java.util.Random;

public class Soldado extends Personaje {

    private int usosRecuperarConjuros = 2;
    private static final Random RNG = new Random();
    //CONSTRUCTORES
    public Soldado(String nombre, int vidaMax) {
        super(nombre, vidaMax);
    }

    @Override
    public String getTipo() {
        return "Soldado";
    }
        //Metodos SOLDADO
    public boolean atacar(Personaje objetivo) {
        if (!estaVivo() || objetivo == null || !objetivo.estaVivo()) return false;

        int danio = 10 + RNG.nextInt(11); // 10-20 puntos de daño
        int nuevaVida = Math.max(0, objetivo.getVidaActual() - danio);
        objetivo.setVidaActual(nuevaVida);
        return true;
    }

    public boolean curarConCoste(Personaje objetivo) {
        if (!estaVivo() || objetivo == null || !objetivo.estaVivo())

            return false;

        int cura = (objetivo.getVidaMax() * 25) / 100;
        int coste = (vidaMax * 10) / 100;

        if (vidaActual <= coste) return false;

        objetivo.setVidaActual(Math.min(objetivo.getVidaMax(), objetivo.getVidaActual() + cura));
        vidaActual = Math.max(0, vidaActual - coste);
        return true;
    }

    public boolean recuperarConjuros(Mago mago) {
        if (!estaVivo() || mago == null || usosRecuperarConjuros <= 0) return false;

        mago.setConjurosRestantes(4);
        usosRecuperarConjuros--;
        return true;
    }
    //meteodo overidde
    @Override
    public String infoBasica() {
        return super.infoBasica() + " | RecupConjuros: " + usosRecuperarConjuros;
    }

    //Getter y Setter

    public int getUsosRecuperarConjuros() {
        return usosRecuperarConjuros;
    }

    public void setUsosRecuperarConjuros(int usosRecuperarConjuros) {
        this.usosRecuperarConjuros = usosRecuperarConjuros;
    }
}
