package model;

public class Lacteo extends Producto implements Vendible {


    private String proteina;

    public Lacteo(int precio, String nombre) {
        super(precio, nombre);
    }


    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
    }

    public String getProteina() {
        return proteina;
    }

    public void setProteina(String proteina) {
        this.proteina = proteina;
    }


    @Override
    public double vender() {
        return 0;
    }
}



