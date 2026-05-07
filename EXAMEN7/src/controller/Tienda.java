package controller;

import model.Almacen;
import model.Bicicleta;
import model.ExceptionPersonal;

import java.util.ArrayList;

public class Tienda {
    private ArrayList<Bicicleta> bicicletasStock;
    private double caja;
    Almacen almacen;

    //Constructores
    public Tienda(ArrayList<Bicicleta> bicicletasStock, double caja, Almacen almacen) {
        this.bicicletasStock = bicicletasStock;
        this.caja = caja;
        this.almacen = almacen;
    }

    public Tienda(double caja){
        this.caja = 0;
    }

    //Metodo
    public void crearAlmacen() throws ExceptionPersonal {
        if (almacen.getNumeroPlazas()<0) {
            throw new ExceptionPersonal("Has superado el numero de plazas"){
            };
        }
    }

    public void agregarAlmacen(Bicicleta bicicleta){

        if (bicicleta.isEstado() == true){
            almacen.agregarBicis(bicicleta);

        }

    }

    public void agregarBici(Bicicleta bicicleta) throws ExceptionPersonal{
        if (almacen.getNumeroPlazas()<0){
            bicicletasStock.add(bicicleta);
            throw new ExceptionPersonal("No se ha podido anadir bici,no hay plazas");
        }
    }

    //Getter y Setter
    public ArrayList<Bicicleta> getBicicletasStock() {
        return bicicletasStock;
    }

    public void setBicicletasStock(ArrayList<Bicicleta> bicicletasStock) {
        this.bicicletasStock = bicicletasStock;
    }

    public double getCaja() {
        return caja;
    }

    public void setCaja(double caja) {
        this.caja = caja;
    }

    public Almacen getAlmacen() {
        return almacen;
    }

    public void setAlmacen(Almacen almacen) {
        this.almacen = almacen;
    }
}