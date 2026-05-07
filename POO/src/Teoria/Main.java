package Teoria;

public class Main {
    public static void main(String[] args) {
        Video video = new Video();
        Video video1 = new Video("Programacion POO","Como se usa POO",120);
        Video video2 = new Video("Recursividad","video2",100);
        /*
        video1.reproducir();
        System.out.println("El segundo actual de video 1 es: "+video1.getSegundoActual());
        video1.irAlInicio();
        System.out.println("El segundo actual de video 1 es: "+video1.getSegundoActual());
        System.out.println("El segundo actual de video 2 es: "+video2.getSegundoActual());
        Video[] listaPeliculas = new Video[]{video1,video2,video};


         */
        Video[] listaPeliculas = new Video[]{video1,video2,video};
        for (Video item :listaPeliculas){
            if (item.getDuracion()>50){
                item.reproducir();
            }
            //reproduce una vez aquellos videos que tiene duracion mas de 50 segundos

        }
        for (Video item:listaPeliculas){
            System.out.println("El segundo actual de video  es: "+item.getTitulo() +item);

        }


    }
}
