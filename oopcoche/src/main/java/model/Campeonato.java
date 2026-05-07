package model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Comparator;
@Data

public class Campeonato {

    //creacione de carrera y ganadoe en arraylist

    private ArrayList<Coche> participantes;
    private ArrayList<Carrera> carreras;
    private Coche ganador;
    //comsrtuctor campeonato

    public Campeonato(){
        this.participantes = new ArrayList<>();
        this.carreras = new ArrayList<>();
        this.ganador = null;
    }
    //creacion de carrera monza
    public void crearCarreraMonza(int km){

        //size 2 pero deberia de poner 4
        if (participantes.size() < 2){
            System.out.println("se necesitan al menos 2 participantes");
            return;
        }
        // tomar los dos primeros participantes
        Carrera carrera = new Carrera(km, participantes.get(0), participantes.get(1));
        carreras.add(carrera);
        System.out.println("carrera Monza creada");
    }


    //agregacion de participantes
    public void agregarParticipante(Coche coche){
        if (!participantes.contains(coche)){
            participantes.add(coche);
            System.out.println("participante agregado");
        } else {
            System.out.println("coche ya agregado");
        }
    }
    //agregacion de carrera

    public void agregarCarrera(Carrera carrera){
        carreras.add(carrera);
        System.out.println("carrera agregada");
    }
        //inicamos campeonatp
    public void iniciarCampeonato(){
        if (participantes.size() < 2 || carreras.isEmpty()){
            System.out.println("se necesitan al menos 2 participantes y 1 carrera");
            return;
        }

        System.out.println("\niniciando campeonato");

        // Reiniciar km de todos los participantes

        for (Coche c : participantes){
            c.frenar(c.getVelocidad());
        }

        // Iniciar todas las carreras
        for (Carrera c : carreras){
            c.iniciarCarrera();
        }

        // Determinar ganador segun km total acumulado
        //posicion 0
        ganador = participantes.get(0);
        for (Coche c : participantes){
            if (c.getKm() > ganador.getKm()) ganador = c;
        }

        System.out.println("\nganador del campeonato:");
        ganador.mostrarDatos();
    }
    //mostrar foreach
    public void mostrarParticipantes(){
        System.out.println("\nparticipantes:");
        for (Coche c : participantes){
            System.out.println(c);
        }
    }

    public Coche getGanador() {
        return ganador;
    }
}
