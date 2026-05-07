package model;

public class Bicicleta extends Vehiculo implements Reparable {
    private String tipo;
    public Bicicleta(String ns, String ma, String mo, Estado e, double p, String t) {
        super(ns, ma, mo, e, p);
        this.tipo = t;
    }
    @Override
    public void reparar() { this.precioBase *= 1.05; } // +5%
}