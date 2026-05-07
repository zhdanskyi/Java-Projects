package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
    private int id_producto;
    private String nombre;
    private int precio;
    private String descripcion;
    private static int contador;

    //Con cada producto se anadira un id(1,2,3,4,5 . . .)
    public Producto(int id_producto){
        this.id_producto = contador++;
        this.id_producto = id_producto;
    }

}
