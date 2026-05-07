package controller;
import java.io.File;
import java.io.IOException;

public class OperacionesFicheros {

    public void crearFicheros(String path){
        File file = new File(path);

        if (!file.exists()){
            try{
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Error en la escritura");
            }
        }else {
            System.out.println(file.getName());
        }
    }

    public void crearCarpeta(String path){

        File file = new File(path);
        if (file.mkdirs()){
            System.out.println();
        }else {
            System.out.println();
        }


        //mkdir = creacion SOLO en una ruta indicada
        //mkidrs = crea TODO,

    }

    public void inforamcionFichero(String path){
        File file = new File(path);
        if (file.isDirectory()){
            System.out.println("Dentro hay "+ file.list().length);
            for (File item: file.listFiles()){
                System.out.println(item.getName());}
        }
    }


}
