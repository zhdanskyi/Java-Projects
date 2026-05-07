package Controller;

import java.io.*;

public class Gestor {

    private ObjectInputStream ObjectInputStream;
    private ObjectOutputStream ObjectOutputStream;


    public void escribirObjeto() throws IOException {
        try {
            ObjectOutputStream = new ObjectOutputStream(new FileOutputStream("src/ficheros"));


        }catch (IOException e ){
            System.out.println("LA ruta no es correcta");
        }finally {
                ObjectOutputStream.close();
        }


    }

}
