package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Perfil {
    private static int contadorID;
    private int id_perfil;
    private String nombre;

    public Perfil(String nombre){
        this.id_perfil = contadorID++;
        this.nombre = nombre;

    }


}
