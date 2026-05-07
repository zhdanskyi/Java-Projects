package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {
    private int id_producto;
    private String nombre;
    private int precio;
    private String descripcion;
    private static int contador;



    public Producto(int id_producto){
        this.id_producto = contador++;
        this.id_producto =id_producto;

    }
}
