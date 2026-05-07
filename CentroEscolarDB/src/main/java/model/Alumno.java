package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class Alumno {
    private long id;
    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;
    private String localidad;


    public Alumno(String nombre, String apellido, String correo, String telefono, String localidad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.localidad = localidad;
    }
}
