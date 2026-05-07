package model;

public class Coche extends Vehiculo{
    private int cc,cv;

    public Coche(int numeroSerie, String marca, String modelo, Estado estado) {
        super(numeroSerie, marca, modelo, estado);
    }

    public Coche(int numeroSerie, String marca, String modelo, Estado estado, int cc, int cv) {
        super(numeroSerie, marca, modelo, estado);
        this.cc = cc;
        this.cv = cv;
    }



    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public int getCv() {
        return cv;
    }

    public void setCv(int cv) {
        this.cv = cv;
    }
}
