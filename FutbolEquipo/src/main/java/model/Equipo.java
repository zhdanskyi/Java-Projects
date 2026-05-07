package model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
@Data
public class Equipo {
    private String nombre;
    private ArrayList<String> posiciones;//
    private int goles;
    // centro defensa ataque
    //- Equipo: nombre, niveles ataque/centro/defensa, goles; atacar() true si fórmula > 90.
    //- Jugador: nombre, posición, calidad; estrella si calidad>90; mostrarDatos.
    //- Equipo (mod): lista de Jugador; agregarJugador; listarDelanteros.
    //- Partido: dos equipos, estado, parte; iniciarPartido (3 ataques por parte); mostrarResultado. Gol si atacar() y ataque > defensa rival.


    public Equipo(){
        posiciones = new ArrayList<>();

    }

}
