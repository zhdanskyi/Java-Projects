package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
@Getter
@Setter
@AllArgsConstructor

public class Alumno implements Serializable {

    //nombre apellido correo idCurso
    private int id;
    private String nombre;
    private String apellido;
    private String correo;
    private int nota;
    private boolean calificado;
    private int id_curso;
    private final int contador = 0;


    public Alumno(String nombre, String apellido, String correo, int idCurso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.id_curso = idCurso;
    }


}


