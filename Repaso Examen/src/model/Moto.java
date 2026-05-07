package model;

public class Moto extends Vehiculo {
    private String transmision;
    private double peso;
    public Moto(String ns, String ma, String mo, Estado e, double p, String t, double pe) {
        super(ns, ma, mo, e, p);
        this.transmision = t; this.peso = pe;
    }
}
