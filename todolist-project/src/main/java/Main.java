import controller.TaskController;
import model.PersonalTask;
import model.Task;

public class Main {
    public static void main(String[] args) {

        TaskController taskController = new TaskController();
        taskController.addTask(new PersonalTask("Jugar a la play",2,"name","madrid",))
        //dos tipos de tarea
        //tarea personal = ubicacion
        //tarea trabajo = fecha de expiration

        //Todo:
        //ListarTareas() -> elegir por tipo,por completada,por correo, por level,todas
        //


    }
}
