import Controller.Controller;
import model.Alumno;
import modelDTO.AlumnoDTO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AlumnoDTO alumnoDTO = new AlumnoDTO();
        Controller controller = new Controller();
        int opcion;
        int x = 10;
        int edad = 10;
        if (edad == 102){
            System.out.println("Eblan");

        }else {
            System.out.println("100");

        }



        do {
            System.out.println("\n---Menu Centro Escolar---");
            System.out.println("1.Registar Alumno");
            System.out.println("2.Calificar Alumno");
            System.out.println("3.Comprobar datos de Alumno");
            System.out.println("4.Mostrar todos Alumnos aprobados"); // not mas ne 5
            System.out.println("5.Mostrar ALumnos de ciclo");
            System.out.println("6.Exportar Datos"); //todods los datos  a alumno.obj
            System.out.println("7.Salir de programa");
            opcion = sc.nextInt();
            switch (opcion){
                case 1->{
                    System.out.println("Nombre: ");
                    String nombre = sc.next();
                    System.out.println("Apellido: ");
                    String apellido = sc.next();
                    System.out.println("Correo: ");
                    String correo = sc.next();
                    System.out.println("ID curso: ");
                    int idCurso = sc.nextInt();
                    alumnoDTO.registrarAlumno(new Alumno(nombre,apellido,correo,idCurso));

                }
                case 2->{}
                case 3->{
                    System.out.println("Indtrouduce el correo del alumno");
                    String correo = sc.next();
                    alumnoDTO.leerAlumno(Boolean.parseBoolean(correo));
                }
                case 4->{}
                case 5->{}
                case 6->{
                    System.out.println("introduce el nombre de alumno");
                    String nombre = sc.next();
                }
                case 7->{}
            }

        }while(opcion!=8);




    }
}
