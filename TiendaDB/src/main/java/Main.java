import APIcontoller.APIcontroller;
import controller.Controller; // este import es vital
import model.Usuario;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Controller controller = new Controller();
        APIcontroller apIcontroller = new APIcontroller();
        Usuario usuarioLogueado = null;
        int opcion;

        do {
            System.out.println("\n1. Login\n2. Registro\n3. Importar API (Admin)\n0. Salir");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.println("Correo:"); String m = sc.next();
                    System.out.println("Pass:"); String p = sc.next();
                    usuarioLogueado = controller.iniciarSesion(m, p);
                    if (usuarioLogueado != null) {
                        if (usuarioLogueado.getId_perfil() == 1) menuAdmin(controller, apIcontroller, sc);
                        else menuCliente(controller, usuarioLogueado, sc);
                    } else System.out.println("datos incorrectos");
                }
                case 2 -> {
                    System.out.println("Nombre:"); String n = sc.next();
                    System.out.println("Mail:"); String ma = sc.next();
                    System.out.println("Pass:"); String pa = sc.next();
                    // pasamos los datos al controller
                    controller.registrarUsuario(new Usuario(0, n, "apellido", ma, pa, 2));
                }
                case 3 -> apIcontroller.getProductos();
            }
        } while (opcion != 0);
    }

    public static void menuAdmin(Controller c, APIcontroller api, Scanner sc) {
        System.out.println("1. Crear Admin\n2. Importar Productos\n3. Vaciar Tablas");
        int op = sc.nextInt();
        switch(op){
            case 2 -> api.getProductos();
            case 3 -> c.vaciarTodo();
        }
    }

    public static void menuCliente(Controller c, Usuario u, Scanner sc) {
        System.out.println("1. Ver datos\n2. Comprar producto (ID)\n3. Ver Carrito\n4. Cambiar Pass");
        int op = sc.nextInt();
        switch (op) {
            case 1 -> System.out.println(u.getNombre() + " " + u.getCorreo());
            case 2 -> {
                System.out.println("ID producto:");
                int idp = sc.nextInt();
                c.comprar(u.getId(), idp);
            }
            case 3 -> c.verCarrito(u.getId());
            case 4 -> {
                System.out.println("Nueva pass:");
                c.cambiarPassword(u.getId(), sc.next());
            }
        }
    }
}