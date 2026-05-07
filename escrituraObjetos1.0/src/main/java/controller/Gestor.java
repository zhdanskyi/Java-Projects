package controller;

import model.Usuario;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Gestor {
    private ObjectInputStream objectInputStream;
    private ObjectOutputStream objectOutputStream;

    public void escribirObjeto(Usuario usuario){
        try{
            objectOutputStream = new ObjectOutputStream(new FileOutputStream("src/main/java/ficheros/objeto.obj"));
            objectOutputStream.writeObject(usuario);
        } catch (IOException e) {
            System.out.println("tu puta madre");
        } finally {
            try{
                objectOutputStream.close();
            } catch (IOException e ){
                System.out.println("Error en el cerrado");
            }
        }
    }


}
