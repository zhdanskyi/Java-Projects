package model;

import java.util.ArrayList;
import java.util.Comparator;

public class CarreraCoches {

    private int km;
    private ArrayList<Coche> participantes;

    public CarreraCoches(int km) {
        this.km = km;
        this.participantes = new ArrayList<>();
    }

    public void inscribirParticipante(Coche coche){
        if (buscarCoche(coche.getMatricula()) != null){
            System.out.println("coche ya en la lista");
        } else {
            if (participantes.size() < 20){
                participantes.add(coche);
                System.out.println("participante agregado");
            } else {
                System.out.println("lista completa");
            }
        }
    }

    private Coche buscarCoche(String mat){
        for (Coche c : participantes){
            if (c.getMatricula().equals(mat)) return c;
        }
        return null;
    }

    public void iniciarCarrera(){
        if (participantes.size() < 2){
            System.out.println("se necesitan al menos 2 coches");
            return;
        }

        // reiniciar km y velocidad
        for (Coche c : participantes){
            c.frenar(c.getVelocidad());
        }

        boolean hayGanador = false;
        int vuelta = 1;

        while (!hayGanador){
            System.out.println("\nvuelta " + vuelta);
            for (Coche c : participantes){
                int avance = (int)(Math.random()*10 + 1);
                c.acelerar(avance);
                System.out.println(c.getMatricula() + " km: " + c.getKm());
                if (c.getKm() >= km) hayGanador = true;
            }
            vuelta++;
        }

        // mostrar ganador
        Coche ganador = participantes.get(0);
        for (Coche c : participantes){
            if (c.getKm() > ganador.getKm()) ganador = c;
        }
        System.out.println("\nganador: " + ganador.getMatricula());
        ganador.mostrarDatos();
    }

    public void mostrarClasificacion(){
        participantes.sort(Comparator.comparingInt(Coche::getKm).reversed());
        System.out.println("\nclasificacion:");
        int pos = 1;
        for (Coche c : participantes){
            System.out.println(pos + ". " + c);
            pos++;
        }
    }

}
