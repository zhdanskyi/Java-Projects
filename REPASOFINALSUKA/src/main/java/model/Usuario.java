package model;

import java.io.Serializable;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L; // Necesario para archivos .obj

    private String nombre;
    private int edad;
    private String uid;

    public Usuario(String nombre, int edad, String uid) {
        this.nombre = nombre;
        this.edad = edad;
        this.uid = uid;
    }

    public int getEdad() {
        return edad;
    }

    public String getUid() {
        return uid;
    }

    @Override
    public String toString() {
        return "Usuario [Nombre=" + nombre + ", Edad=" + edad + ", UID=" + uid + "]";
    }
}