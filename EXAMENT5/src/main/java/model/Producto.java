package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data               // getters y setters
@NoArgsConstructor  // constructor vacío
@AllArgsConstructor // constructor con todos los atributos
public class Producto {
    private String nombre;
    private int precio;

    public void mostrarDatosProducto() {
        System.out.println("nombre = " + nombre);
        System.out.println("precio = " + precio);
    }
}
