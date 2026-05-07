package model;

public abstract class Vehiculo {
    private int numeroSerie;
    private String marca;
    private String modelo;
    private Estado estado;


    @Override
    public String toString() {
        return "Vehiculo{" +
                "numeroSerie=" + numeroSerie +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", estado=" + estado +
                '}';
    }

    public Vehiculo(int numeroSerie, String marca, String modelo, Estado estado) {
        this.numeroSerie = numeroSerie;
        this.marca = marca;
        this.modelo = modelo;
        this.estado = estado;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }
}
