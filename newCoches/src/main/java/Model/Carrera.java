package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Carrera {

    private int kmDistancia;
    private Coche participante1;
    private Coche participante2;

    public void iniciarCarrera() {
        if (participante1 == null || participante2 == null) {
            System.out.println("Se necesitan dos participantes para iniciar la carrera.");
            return;
        }

        // Reiniciar km de los coches
        participante1.setKm(0);
        participante2.setKm(0);

        int numeroVuelta = 1;
        boolean carreraTerminada = false;

        System.out.println("Iniciando carrera de " + kmDistancia + " km entre:");
        participante1.mostrarDatos();
        participante2.mostrarDatos();

        while (!carreraTerminada) {
            System.out.println("\nVuelta " + numeroVuelta);

            // Avance aleatorio entre 1 y 10 km por vuelta
            participante1.acelerar((int)(Math.random() * 10 + 1));
            participante2.acelerar((int)(Math.random() * 10 + 1));

            System.out.println("Coche 1 (" + participante1.getMatricula() + "): " + participante1.getKm() + " km");
            System.out.println("Coche 2 (" + participante2.getMatricula() + "): " + participante2.getKm() + " km");

            if (participante1.getKm() >= kmDistancia || participante2.getKm() >= kmDistancia) {
                carreraTerminada = true;
            }

            numeroVuelta++;
        }

        // Determinar ganador
        System.out.println("\n🏁 Resultado de la carrera:");
        if (participante1.getKm() >= kmDistancia && participante2.getKm() >= kmDistancia) {
            if (participante1.getKm() == participante2.getKm()) {
                System.out.println("Empate");
            } else if (participante1.getKm() > participante2.getKm()) {
                System.out.println("Ganador: " + participante1.getMatricula());
                participante1.mostrarDatos();
            } else {
                System.out.println("Ganador: " + participante2.getMatricula());
                participante2.mostrarDatos();
            }
        } else if (participante1.getKm() >= kmDistancia) {
            System.out.println("Ganador: " + participante1.getMatricula());
            participante1.mostrarDatos();
        } else {
            System.out.println("Ganador: " + participante2.getMatricula());
            participante2.mostrarDatos();
        }

        System.out.println("\n📊 Distancias finales:");
        System.out.println("Coche 1: " + participante1.getKm() + " km");
        System.out.println("Coche 2: " + participante2.getKm() + " km");
    }
}
