package model;

import java.util.ArrayList;

public class Almacen {
    private int numeroPlazas;
    private ArrayList<Bicicleta> bicisReparar;

    //Constructores
    public Almacen(int numeroPlazas, ArrayList<Bicicleta> bicisReparar) {
        this.numeroPlazas = numeroPlazas;
        this.bicisReparar = bicisReparar;
    }

    public Almacen(int numeroPlazas){
        this.numeroPlazas = 0;
    }

    //metodos
    public void agregarBicis(Bicicleta bicicleta){
        if (bicisReparar.size() >=numeroPlazas){
            System.out.println("No hay plazas libres en el almacen");
        }else {
            bicisReparar.add(bicicleta);
           bicicleta.setEstado(false);
        }
    }

    //eliminar bicicleta si esta reparada
    public void biciReparada(Bicicleta bicicleta){
        if (bicicleta.isEstado() ==  false){
            bicisReparar.remove(bicicleta);
        }
    }

    //Getter y Setter
    public int getNumeroPlazas() {
        return numeroPlazas;
    }

    public void setNumeroPlazas(int numeroPlazas) {
        this.numeroPlazas = numeroPlazas;
    }

    public ArrayList<Bicicleta> getBicisReparar() {
        return bicisReparar;
    }

    public void setBicisReparar(ArrayList<Bicicleta> bicisReparar) {
        this.bicisReparar = bicisReparar;
    }
    //Metodos
}
