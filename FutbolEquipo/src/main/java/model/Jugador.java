package model;

import lombok.Data;

@Data
public class Jugador {
    private String nombre;
    private int poscion;
    private int calidad;
    public Jugador(){}


    //mostar datos
    @Override
    public String toString() {
        return "Jugador{" +
                "nombre='" + nombre + '\'' +
                ", poscion=" + poscion +
                ", calidad=" + calidad +
                '}';
    }
}
