import controller.TiendaController;
import model.User;

public class Main {
    public static void main(String[] args) {
        TiendaController tiendaController = new TiendaController();
        tiendaController.signInUser(new User("Name","LastNAme","adasd@asdasd","adadas",12312313));
    }
}
