package model;

public class Moto extends Vehiculo{
    private int transmicion,peso;

    public Moto(int numeroSerie, String marca, String modelo, Estado estado) {
        super(numeroSerie, marca, modelo, estado);
    }
}
