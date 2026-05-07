import controller.OperacionesFicheros;

public class Main {
    public static void main(String[] args) {

        OperacionesFicheros operacionesFicheros = new OperacionesFicheros();

       // operacionesFicheros.crearCarpeta("src/main/java/resources11/carpeta1");
        //operacionesFicheros.crearFicheros("src/main/java/resources11/fichero1.txt");

        //operacionesFicheros.crearCarpeta("src/main/java/carpetatest2");
        //operacionesFicheros.crearFicheros("src/main/java/carpetatest2/zalupa.txt");

        operacionesFicheros.inforamcionFichero("carpetatest2/zalupa.txt");

    }
}
