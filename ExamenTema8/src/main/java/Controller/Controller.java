package Controller;

import model.Alumno;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class Controller implements Serializable {
    //objeect controller


    public void leerRegistro(Alumno alumno){
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(String.valueOf(alumno)));
            Object object = objectInputStream.readObject();
            for (Alumno a : (ArrayList<Alumno>) object
            ){
                System.out.println(alumno);
            }
        }catch (IOException e ){
            System.out.println("Se produjo un error en la lectura de objeto");
        }catch (ClassNotFoundException e ){
            System.out.println("error");
            e.printStackTrace();
        }
    }
}
