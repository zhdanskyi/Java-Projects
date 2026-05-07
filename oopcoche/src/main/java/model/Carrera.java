package model;

public class Carrera {

    private int kmDistancia;
    private Coche participante1;
    private Coche participante2;

    public Carrera(int kmDistancia, Coche participante1, Coche participante2){
        this.kmDistancia = kmDistancia;
        this.participante1 = participante1;
        this.participante2 = participante2;
        // reiniciar km y velocidad
        this.participante1.frenar(participante1.getVelocidad());
        this.participante2.frenar(participante2.getVelocidad());
    }

    public void iniciarCarrera(){
        if (participante1 == null || participante2 == null){
            System.out.println("se necesitan dos participantes");
            return;
        }

        int vuelta = 1;
        boolean fin = false;

        while (!fin){
            System.out.println("\nvuelta " + vuelta);

            int avance1 = (int)(Math.random()*10 + 1);
            int avance2 = (int)(Math.random()*10 + 1);

            participante1.acelerar(avance1);
            participante2.acelerar(avance2);

            System.out.println("coche 1 km: " + participante1.getKm());
            System.out.println("coche 2 km: " + participante2.getKm());

            if (participante1.getKm() >= kmDistancia || participante2.getKm() >= kmDistancia){
                fin = true;
            }

            vuelta++;
        }

        System.out.println("\nganador:");
        if (participante1.getKm() > participante2.getKm()){
            participante1.mostrarDatos();
        } else if (participante2.getKm() > participante1.getKm()){
            participante2.mostrarDatos();
        } else {
            System.out.println("empate");
            participante1.mostrarDatos();
            participante2.mostrarDatos();
        }

        System.out.println("\ndatos finales km:");
        System.out.println("coche 1: " + participante1.getKm());
        System.out.println("coche 2: " + participante2.getKm());
    }
}
