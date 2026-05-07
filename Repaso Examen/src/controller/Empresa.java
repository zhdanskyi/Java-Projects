package controller;

import model.*;
import java.util.ArrayList;

public class Empresa {
    private ArrayList<Vehiculo> stock = new ArrayList<>();
    private double caja = 0;

    public void agregarVehiculo(Vehiculo v) { stock.add(v); }

    public void mostrarStock() {
        if (stock.isEmpty()) System.out.println("Stock vacío.");
        for (Vehiculo v : stock) System.out.println(v);
    }

    public void repararVehiculo(String sn) throws Exception {
        for (Vehiculo v : stock) {
            if (v.getNumeroSerie().equalsIgnoreCase(sn)) {
                if (v instanceof Reparable) {
                    ((Reparable) v).reparar();
                    System.out.println("Vehículo " + sn + " reparado.");
                    return;
                } else {
                    throw new Exception("Error: No se puede arreglar " + v.getClass().getSimpleName() + " (falta capacidad).");
                }
            }
        }
        System.out.println("Vehículo no encontrado.");
    }

    public void venderVehiculo(String sn) {
        for (int i = 0; i < stock.size(); i++) {
            if (stock.get(i).getNumeroSerie().equalsIgnoreCase(sn)) {
                caja += stock.get(i).calcularPrecioVenta();
                stock.remove(i);
                System.out.println("Vendido SN: " + sn);
                return;
            }
        }
    }

    public double getCaja() { return caja; }
}