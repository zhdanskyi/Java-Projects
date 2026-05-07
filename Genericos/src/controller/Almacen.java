package controller;

import java.util.ArrayList;

public class Almacen {
    private ArrayList listaPrdductos;
    private double caja;


    public Almacen(ArrayList listaPrdductos, double caja) {
        this.listaPrdductos = listaPrdductos;
        this.caja = caja;
    }

    public Almacen(){
        listaPrdductos = new ArrayList();
    }


    public void agregarProductos(Object prodcuto){
        this.listaPrdductos.add(prodcuto);
    }





    public ArrayList getListaPrdductos() {
        return listaPrdductos;
    }

    public void setListaPrdductos(ArrayList listaPrdductos) {
        this.listaPrdductos = listaPrdductos;
    }

    public double getCaja() {
        return caja;
    }

    public void setCaja(double caja) {
        this.caja = caja;
    }
}
