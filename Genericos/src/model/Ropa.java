package model;

public class Ropa extends Producto {

    public Ropa(int precio, String nombre) {
        super(precio, nombre);
    }

    private String tela;
    private boolean procesada;


    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
    }

    public Ropa(int precio, String nombre, String tela, boolean procesada) {
        super(precio, nombre);
        this.tela = tela;
        this.procesada = procesada;
    }

    public String getTela() {
        return tela;
    }

    public void setTela(String tela) {
        this.tela = tela;
    }

    public boolean isProcesada() {
        return procesada;
    }

    public void setProcesada(boolean procesada) {
        this.procesada = procesada;
    }
}
