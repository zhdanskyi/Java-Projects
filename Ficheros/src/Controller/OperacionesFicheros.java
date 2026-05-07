package Controller;

import java.io.File;

public class OperacionesFicheros {


    public void informacionFichero(String path) {
       /* // src/resources/carpeta1.txt
        File file = new File(path);
        System.out.println("Es un fichero?"+file.isFile());
        System.out.println("Es una carpeta?"+file.isDirectory());
        System.out.println("Puedo leerlo?"+file.canRead());
        System.out.println("Que tamanio tiene?"+file.length());
        System.out.println("Existe?"+file.exists());

        if (file.isDirectory()){
            System.out.println("El numero de elementos quer hay dentro es de :"+file.listFiles().length);
            for (File item:file.listFiles()){
                System.out.println("\t"+item.getName());
                if (item.isDirectory()){
                    for (File item1:item.listFiles()){
                        System.out.println("\t"+item1.getName());
                    }
                }
            }
        }
    }

        */

        File file =  new File(path);
        if (file.isDirectory()){
            for (File item:file.listFiles()){
                    System.out.println("\t"+item.getAbsolutePath());
            }
        }
    }
}
