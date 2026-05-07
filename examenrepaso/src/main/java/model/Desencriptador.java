package model;

import java.io.*;

public class Desencriptador {


    File file;
    FileReader fileReader;
    BufferedReader bufferedReader;
    FileWriter fileWriter;
    PrintWriter printWriter;

    public void desencritpar() {

        try {
            bufferedReader =
                    new BufferedReader(new FileReader("src/main/java/ficheros/codigos.txt"));
            // si hay mas lineas con while para lecturas recurrentes
            String linea = bufferedReader.readLine();
            String[] codigosStr = linea.split(" ");
            for (String item : codigosStr) {
                int codigo = Integer.parseInt(item);
                char letra = (char) codigo;
                System.out.print(letra);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No se encuentra el fichero");
        } catch (IOException e) {
            System.out.println("Error en la lectura");
        }

    }
}
