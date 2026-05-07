import controller.Funcionalidad;

public class Main {
    public static void main(String[] args) {
        Funcionalidad funcionalidad = new Funcionalidad();

        funcionalidad.decodificar("src/main/java/ficheros/ejercicio1.txt",2);
        funcionalidad.decodificar("src/main/java/ficheros/ejercicio2.txt",3);
        funcionalidad.lecturaObject("src/main/java/ficheros/ejercicio3.obj");


    }
}
