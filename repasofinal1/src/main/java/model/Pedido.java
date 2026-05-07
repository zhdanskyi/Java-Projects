package model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor


public class Pedido {
    private boolean estado;
    private Cliente cliente;
    private ArrayList<Producto> productos;
    private double cuenta;

    public Pedido(Cliente cliente2){
        this.cuenta = 0;
        this.estado = false;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto){
        if (producto==null){
            System.out.println("No hay ningun producto");
            return;
        }
        if (producto==null){
            productos = new ArrayList<>();
        }
        productos.add(producto);
        cuenta+=producto.getPrecio();
        System.out.println("Producto se ha anadido con exito!");
    }
    public void listarDatos(){
        if (productos.isEmpty()){
            System.out.println("No hay productos");
            return;
        }else {
            for (Producto p:productos){
                p.mostrarDatosProducto();
            }
            System.out.println("Total pedido: "+cuenta);
        }
    }

}
