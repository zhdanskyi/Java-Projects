package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class Pedido {

    private boolean estado;                 // false = pendiente, true = cobrado
    private Cliente cliente;               // un solo cliente
    private ArrayList<Producto> productos; // lista de productos
    private double cuenta;                 // total

    public Pedido(){
        productos = new ArrayList<>();
    }
    // Constructor cómodo para un pedido nuevo vacío
    public Pedido(Cliente cliente) {
        this.estado = false;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.cuenta = 0;
        //hacer este const
    }


    //y luego uno vacio  ====  public Pedido(){
    // productos = new ArrayLisy<>;}
    // Agregar producto
    public void agregarProducto(Producto producto) {
        if (producto == null) {
            System.out.println("No hay producto para añadir");
            return;
        }
        productos.add(producto);
        cuenta += producto.getPrecio();
        System.out.println("Producto se ha añadido al pedido");
    }

    // Listar productos
    public void listarProductos() {
        if (productos == null || productos.isEmpty()) {
            System.out.println("El pedido no tiene productos");
            return;
        }
        for (Producto item : productos) {
            item.mostrarDatosProducto();
        }
        System.out.println("Total pedido: " + cuenta);
    }
}
