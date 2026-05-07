package model;

import java.io.*;

public class Decodificador {
    File file;
    FileReader fileReader;
    BufferedReader bufferedReader;
    FileWriter fileWriter;
    PrintWriter printWriter;

    public void decodificar(int fase){
        try{
            fileReader = new FileReader("src/main/java/ficheros/ejercicio1");
            int codigo;
            while((codigo = fileReader.read()) != -1){
                char letra  = (char) (codigo / fase);
                System.out.println(letra);
            }
            System.out.println();
        } catch (FileNotFoundException e ){
            System.out.println("El fichero no se encuentra");
        } catch (IOException e) {
            System.out.println("Error de la lectura");
        }
    }


}
