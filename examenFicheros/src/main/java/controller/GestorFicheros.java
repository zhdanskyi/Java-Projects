package controller;
import model.Libros;
import java.io.*;
import java.util.ArrayList;

public class GestorFicheros {
    FileReader fileReader;
    BufferedReader reader;
    FileWriter fileWriter;

    ObjectInputStream objectInputStream;
    ObjectOutputStream objectOutputStream;

    //Rutas
    String ejercicio1TXT = "src/main/java/ficheros/ejercicio1.txt";
    String rutaOBJ = "src/main/java/ficheros/libros.obj";
    String alumnoOBJ = "src/main/java/ficheros/Alumnos.obj";
    //Lo consegui

    //ejercicio1.txt
    public  void descifrar(){
        try {
            reader = new BufferedReader(new FileReader(ejercicio1TXT));
        String linea = reader.readLine();
        String[] codigo = linea.split(" ");
        for (String item : codigo){
            int codigoFinal = Integer.parseInt(item);
            char letra = (char) codigoFinal;
            System.out.println(letra);
        }
        }catch (IOException e  ){
            System.out.println("Archivo no encontrado");
        }
    }
    //ejercicio2.obj
    public ArrayList<Libros> exportar() {
        try {
            objectOutputStream = new ObjectOutputStream(new FileOutputStream(rutaOBJ));
            objectInputStream = new ObjectInputStream(new FileInputStream(rutaOBJ));


        } catch (FileNotFoundException e) {
            System.out.println("El archivo no se encontro");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return null;
    }


    public void lecturaAlumnos(){
        try{
       objectOutputStream= new ObjectOutputStream(new FileOutputStream(alumnoOBJ));
       objectInputStream = new ObjectInputStream(new FileInputStream(alumnoOBJ));



        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
