package model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
@Data
@AllArgsConstructor
public class Gasolinera {
    private String nombre;
    private ArrayList<String> listaSurtidores;
    private int ganancias;
    //getGanancias


}
