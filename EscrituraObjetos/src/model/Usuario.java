package model;

import java.io.Serial;
import java.io.Serializable;

public class  Usuario  implements Serializable {
    private String nombre,apellido,dni;
    private final static Long serialVersionUID = 1L;

    public Usuario(){

    }

    public Usuario(String nombre, String apellido,String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

}
