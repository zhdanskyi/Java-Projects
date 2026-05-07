package controller;

import model.Usuario;

import java.io.*;
import java.sql.SQLOutput;

public class Funcionalidad {
    String rutaTXT = "src/main/java/ficheros/ejercicio1.txt";
    String rutaTXT2 = "src/main/java/ficheros/ejercicio2.txt";
    String rutaOBJ = "src/main/java/ficheros/ejercicio3.obj";

    FileReader reader;
    BufferedReader bufferedReader;
    ObjectInputStream objectInputStream;

    public void decodificar(String ruta,int fase){
        try {
        reader = new FileReader(ruta);
        int codigo;
        while((codigo = reader.read())!= -1){
            char letra = (char) (codigo/fase);
            System.out.println(letra);
        }
        System.out.println();

        }catch (FileNotFoundException e ){
            System.out.println("Archivo no encontrado");
        }catch (IOException e){
            System.out.println("Error en la lectura");
        }finally {
            try{
                if (reader!=null){
                    reader.close();
                }
            }catch (IOException e){
                System.out.println("Error en el cerrado de flujo");
            }
        }
    }

    //LEER Objct

    public void lecturaObject(String ruta){
        Usuario usuarioEDAD = null;
        try{
            objectInputStream = new ObjectInputStream(new FileInputStream(ruta));
            while(true){
                Usuario user = (Usuario) objectInputStream.readObject();
                System.out.println("Leido" + user.toString());
                if (usuarioEDAD == null){
                    usuarioEDAD = user;
                }

            }
        }catch (EOFException e ){
            System.out.println("fin de lectura");
        }catch(FileNotFoundException e ){
            System.out.println("Archivo no encontrado");
        }catch (Exception e){
            System.out.println("Erro en el cerrado de flujo");
        }

    }


    public void descifrar(String ruta,int fase){
        String mensajeFinal ="";
        FilterReader reader = null;
        int codigo;
        try{
            reader = new FileReader(ruta);
            while((codigo = reader.read())!=-1){
                char letraReal = (char) (codigo/fase);
                mensajeFinal = mensajeFinal + letraReal;
            }
        }catch(FileNotFoundException){
            System.out.println("Archi");
        }
    }

}
