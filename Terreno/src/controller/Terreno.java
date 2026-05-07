package controller;

import model.Casa;

public class Terreno extends Casa {
    private Casa casa; //en vez de extends
    private double m2;
    private Orientacion orientacion;
    private double valoracion;

    private double m2OcupadosAnexos;

    public Terreno() {
        this.casa = null;
        this.m2OcupadosAnexos = 0;
    }

    public Terreno(double m2, Orientacion orientacion, double valoracion) {
        this.m2 = m2;
        this.orientacion = orientacion;
        this.valoracion = valoracion;
        this.casa = null;
        this.m2OcupadosAnexos = 0;
    }

    public Terreno(Casa casa, double m2, Orientacion orientacion, double valoracion) {
        this.casa = casa;
        this.m2 = m2;
        this.orientacion = orientacion;
        this.valoracion = valoracion;
        this.m2OcupadosAnexos = 0;
    }


    //TODO METODOS
    public boolean construirCasa(Casa nuevaCasa) {
        if (nuevaCasa == null) return false;
        if (this.casa != null) return false;
        if (nuevaCasa.getM2() > this.m2) return false;
        this.casa = nuevaCasa;
        return true;
    }

    public void revalorizarCasa() {
        if (casa == null) return;

        double incremento = 0.25;

        if (casa.getM2() > 100) {
            incremento = 0.30;
        }
        if (casa.getM2() > 100 && casa.isPiscina()) {
            incremento = 0.50;
        }

        valoracion = valoracion + (valoracion * incremento);
    }



    public boolean construirAnexo(double metros) {
        if (metros <= 0) return false;
        if (casa == null) return false;



        double ocupacionActual = casa.getM2() + m2OcupadosAnexos;

        if (ocupacionActual + metros <= m2) {
            m2OcupadosAnexos += metros;
            return true;
        }
        return false;
    }

    public double getM2DisponiblesEnTerreno() {
        double ocupacionCasa = (casa == null) ? 0 : casa.getM2();
        return m2 - (ocupacionCasa + m2OcupadosAnexos);
    }

    public Casa getCasa() {
        return casa;
    }

    public void setCasa(Casa casa) {
        this.casa = casa;
    }

    public double getM2() {
        return m2;
    }

    public void setM2(double m2) {
        this.m2 = m2;
    }

    public Orientacion getOrientacion() {
        return orientacion;
    }

    public void setOrientacion(Orientacion orientacion) {
        this.orientacion = orientacion;
    }

    public double getValoracion() {
        return valoracion;
    }

    public void setValoracion(double valoracion) {
        this.valoracion = valoracion;
    }

    public double getM2OcupadosAnexos() {
        return m2OcupadosAnexos;
    }

    public void setM2OcupadosAnexos(double m2OcupadosAnexos) {
        this.m2OcupadosAnexos = m2OcupadosAnexos;
    }



    @Override
    public String toString() {
        return "Terreno{" +
                "m2=" + m2 +
                ", orientacion=" + orientacion +
                ", valoracion=" + valoracion +
                ", m2OcupadosAnexos=" + m2OcupadosAnexos +
                ", m2Disponibles=" + getM2DisponiblesEnTerreno() +
                ", casa=" + (casa == null ? "SIN CASA" : casa.toString()) +
                '}';
    }
}
