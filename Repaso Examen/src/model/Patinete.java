package model;

public class Patinete extends Vehiculo implements Reparable {
    private int autonomia;
    public Patinete(String ns, String ma, String mo, Estado e, double p, int a) {
        super(ns, ma, mo, e, p);
        this.autonomia = a;
    }
    @Override
    public void reparar() { this.precioBase *= 1.10; } // +10%
}
