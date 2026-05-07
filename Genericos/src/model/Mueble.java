package model;

public class Mueble extends Producto implements Vendible {

    public Mueble(int precio, String nombre) {
        super(precio, nombre);
    }

    private String categoria;
    private String tamanio;


    @Override
    public void mostrarDatos() {
        super.mostrarDatos();

    }

    public Mueble(int precio, String nombre, String categoria, String tamanio) {
        super(precio, nombre);
        this.categoria = categoria;
        this.tamanio = tamanio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    @Override
    public double vender() {
        return 0;
    }
}
