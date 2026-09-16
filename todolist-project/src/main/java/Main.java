import controller.FileController;
import controller.TaskController;
import model.Person;
import model.WorkTask;

public class Main {
    public static void main(String[] args) {
        FileController fileController = new FileController();
        TaskController taskController = new TaskController();
       // Task task = new Task("name",1,new Person("name","surname","mail","sdada"));
        //taskController.addTask(new PersonalTask("Jugar a la play",2,"name","madrid"));
        //dos tipos de tarea
        //tarea personal = ubicacion
        //tarea trabajo = fecha de expiration

        //Todo:
        //ListarTareas() -> elegir por tipo,por completada,por correo, por level,todas
        //
        //Person person1 = new Person("name","surname","mail","asdasd");

        //taskController.addTask("name",5,false,person1,123123);
        taskController.addTask(new WorkTask("asdas",2,new Person("name", "surname", "mail", "y9df")));
        fileController.exportCsv1();
    }
}
