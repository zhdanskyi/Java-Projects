import Controller.Controller;
import database.DBConnector;
import dto.AlumnoDTO;
import model.Alumno;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        AlumnoDTO alumnoDTO = new AlumnoDTO();
        Scanner  scanner = new Scanner(System.in);

        Controller controller;

        // pido los datos por consola
        /*Alumno alumno = new Alumno("Jose", "Garcia", "jose@gmail.com", 1234);
        boolean resultado = false;
        boolean fallo = false;
        do {
            try {
                resultado = alumnoDTO
                        .addUser(alumno);
                fallo = false;
            } catch (SQLException e) {
                fallo = true;
                System.out.println("Error en un mail duplicado, por favor introduce nuevamente el mail");
                Scanner scanner = new Scanner(System.in);
                String mail = scanner.next();
                alumno.setCorreo(mail);
            }
        }while (fallo);
        System.out.println("Usuario insertado correctamente");*/
        /*
        Crear un programa que pida por consola el nombde, apellido, correo y telefono del usuario
        En caso de insercion correcta -> sout("dato insertado correctamente")
        En caso de error en duplicidad -> indica un mail diferente, y lo vuelve a intentars
         */

        //CREAR EN BBDD
        /*int row = alumnoDTO.addUserPS(new Alumno("Ma123tias","Gom123ez","molavuenass@gmail.com","234236","Madrid"));
        System.out.println("El numero de filas afectadas es de: "+row);
        int row1 = alumnoDTO.addUserPS(new Alumno("O123leh","Gomez","opapopa@gmail.com","23412123356","Madrid"));
        System.out.println("El numero de filas afectadas es de: "+row);


         */
        System.out.println("Sistema de registro de usuarios");
        int opcion = -1;

        do {
            System.out.println("1.Insertar usuario");
            System.out.println("2.Que quieres hacer");
            opcion = scanner.nextInt();
            switch (opcion){
                case 1 ->{
                    System.out.println("Indica nombre");
                    String nombre = scanner.nextLine();
                    System.out.println("Inidca apellido ");
                    String apellido = scanner.nextLine();
                    System.out.println("Correo ");
                    String correo = scanner.nextLine();
                    System.out.println("Indica telefono");
                    int telefono = scanner.nextInt();

                    controller.registrarAlumno(nombre,apellido,correo,telefono);


                }
            }
        }while (opcion>=5);













        /*
        Crear un programa que permita indicar una localidad y cuanto sube la couta
        // capturar todos los usuarios de esa localidad y subirles la cuota en lo que estipule lo indicado
        MADRID, 500
         */
    }
}