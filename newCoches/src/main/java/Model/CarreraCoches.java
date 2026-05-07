package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Comparator;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarreraCoches {

    private int km;
    private ArrayList<Coche> participantes;

    public CarreraCoches(int km) {
        this.km = km;
        this.participantes = new ArrayList<>();
    }

    // Inscribir participante
    public void inscribirParticipante(Coche coche){
        if (buscarCoche(coche.getMatricula()) != null){
            System.out.println("Coche ya inscrito");
        } else {
            if (participantes.size() < 20){
                participantes.add(coche);
                System.out.println("Participante agregado");
            } else {
                System.out.println("Lista completa (máximo 20)");
            }
        }
    }

    // Buscar coche por matrícula
    private Coche buscarCoche(String mat){
        for (Coche coche: participantes) {
            if (coche.getMatricula().equals(mat)){
                return coche;
            }
        }
        return null;
    }

    // Iniciar carrera
    public void iniciarCarrera(){
        if (participantes.size() < 2){
            System.out.println("Se necesitan al menos 2 coches para iniciar la carrera.");
            return;
        }

        System.out.println("Iniciando carrera de " + km + " km");

        // Reiniciar km de los coches
        for (Coche c : participantes){
            c.setKm(0);
        }

        boolean hayGanador = false;
        int numeroVuelta = 1;

        while (!hayGanador){
            System.out.println("\nVuelta " + numeroVuelta);
            for (Coche coche : participantes) {
                int avance = (int) (Math.random() * 10 + 1); // avance aleatorio 1-10 km
                coche.acelerar(avance);
                System.out.println(coche.getMatricula() + " -> Total: " + coche.getKm() + " km");

                if (coche.getKm() >= km){
                    hayGanador = true;
                }
            }
            numeroVuelta++;
        }

        // Determinar ganador
        Coche ganador = participantes.get(0);
        for (Coche coche : participantes){
            if (coche.getKm() > ganador.getKm()){
                ganador = coche;
            }
        }

        System.out.println("\n🏁 El ganador es: " + ganador.getMatricula());
        ganador.mostrarDatos();
    }

    // Mostrar clasificación por km
    public void mostrarClasificacion(){
        if (participantes.isEmpty()){
            System.out.println("No hay participantes inscritos.");
            return;
        }

        participantes.sort(Comparator.comparingInt(Coche::getKm).reversed());
        System.out.println("\n=== Clasificación ===");
        for (int i = 0; i < participantes.size(); i++){
            System.out.println((i + 1) + ". " + participantes.get(i));
        }
    }

    // Repartir puntos
    public void repartirPuntos(){
        if (participantes.isEmpty()){
            System.out.println("No hay participantes para repartir puntos.");
            return;
        }

        // Reiniciar puntos
        for (Coche c : participantes){
            c.setPuntos(0);
        }

        // Ordenar por km descendente
        participantes.sort(Comparator.comparingInt(Coche::getKm).reversed());

        // Reparto de puntos: 1º 10, 2º 5, 3º 3, resto 1
        if (participantes.size() >= 1) participantes.get(0).sumarPuntos(10);
        if (participantes.size() >= 2) participantes.get(1).sumarPuntos(5);
        if (participantes.size() >= 3) participantes.get(2).sumarPuntos(3);
        for (int i = 3; i < participantes.size(); i++) participantes.get(i).sumarPuntos(1);

        System.out.println("📊 Puntos repartidos según km recorridos.");
    }
}
4rettrr547yyrt67