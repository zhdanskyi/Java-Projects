package model;

public abstract class Vehiculo {
    protected String numeroSerie, marca, modelo;
    protected Estado estado;
    protected double precioBase;

    public Vehiculo(String numeroSerie, String marca, String modelo, Estado estado, double precioBase) {
        this.numeroSerie = numeroSerie;
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
        this.precioBase = precioBase;
    }

    public double calcularPrecioVenta() {
        return precioBase * estado.getIncremento();
    }

    public String getNumeroSerie() { return numeroSerie; }

    @Override
    public String toString() {
        return String.format("[%s] SN: %s | %s %s | Precio: %.2f€",
                getClass().getSimpleName(), numeroSerie, marca, modelo, calcularPrecioVenta());
    }
}