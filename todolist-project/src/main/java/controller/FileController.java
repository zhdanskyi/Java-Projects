package controller;

import model.Task;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileController {
    File file = new File("src/main/task/task.csv");
    FileWriter fileWriter = null;
    PrintWriter printWriter = null;
    BufferedReader bufferedReader;
    private String basePath = "src/main/task";
    public void exportCsv1(ArrayList taskList){
        try{
            file.createNewFile();
            printWriter = new PrintWriter(file);
            bufferedReader = new BufferedReader(new FileReader(file));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally{
            try {
                fileWriter.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
    public void exportCSV(List<Task> listAll,String mail){
        file = new File(basePath+mail+ ".csv");
        if (!file.exists()){
            file.createNewFile()
        }

        fileWriter = new FileWriter(file);
        fileWriter.write("id,title,level,mail,type");
        listAll.forEach(task ->fileWriter.write(task.exportSCV).getLast);





    }
}
