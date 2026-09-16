package controller;

import model.Task;

import java.util.ArrayList;

public class TaskController {

    private ArrayList<Task> tasksList;
    private long id;
    FileController fileController;

    //Inicializer empty ArrayList
    public TaskController(){
        tasksList = new ArrayList<>();

    }
    //methods
    //add tarea -> public return boolean
    //listar tareas

    public boolean addTask(Task task){
     //anadir tareak
        //anadri un ID a cada task y que se autoasigne
        if (task.getTitle().equals("fallo")){
            return false;

        }
        id++;
        return tasksList.add(task);
    }

    public void listTaks(){
        tasksList.stream().forEach(Task::showData);
        tasksList.stream().filter(task -> task.getPerson().getName().equals("name")).
                toList().forEach(Task::showData);

    }

    public void exportCSV(){
        System.out.println("Exportacion de tarea a CSV");
        fileController.exportCsv1();

    }

}
