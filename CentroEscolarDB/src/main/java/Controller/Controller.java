package Controller;

import dto.AlumnoDTO;
import model.Alumno;

import java.sql.SQLException;
import java.util.Scanner;

public class Controller {
    //la logica contra BBDD
    //quiero una insercion y actuar si el dato no se inserta
    private AlumnoDTO alumnoDTO;

    public Controller(){
        this.alumnoDTO = new AlumnoDTO();
    }
    public void registrarAlumno(Alumno alumno){
        //nesecito el DTO
        System.out.println("Procdemos a insertar el usuario");
        alumnoDTO.addUserPS(alumno);
        Scanner scanner = new Scanner(System.in);
    }



}
