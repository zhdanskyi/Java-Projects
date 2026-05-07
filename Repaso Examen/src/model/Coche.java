package model;

public class Coche extends Vehiculo {
    private int cv, cc;
    public Coche(String ns, String ma, String mo, Estado e, double p, int cv, int cc) {
        super(ns, ma, mo, e, p);
        this.cv = cv; this.cc = cc;
    }
}