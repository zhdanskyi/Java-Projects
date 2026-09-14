package controller;

import model.Task;

import java.util.ArrayList;
import java.util.Objects;

public class TaskController {

    private ArrayList<Task> tasksList;
    private long id;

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





}
