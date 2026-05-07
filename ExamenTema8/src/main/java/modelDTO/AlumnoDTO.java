package modelDTO;

import DBConnector.DBConnector;
import model.Alumno;
import utils.SchemDB;

import java.sql.*;
import java.util.List;

public class AlumnoDTO {
    private Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;
    private Statement statement;


    //los metodos son public int o boolean porque trabajan con bd.
        //8 junto con tabla

    //CREATE:
    public int registrarAlumno(Alumno alumno){
        connection = DBConnector.getConnection();
        //inicamos la query:

        String query = String.format("INSERT INTO %s (%s,%s,%s,%s,%s,%s,%s) VALUES(?,?,?,?,?,?,?)",
                SchemDB.TAB_ALUMNOS,SchemDB.COL_ID_ALUMNO,SchemDB.COL_NAME_ALUMNO,SchemDB.COL_SURNAME_ALUMNO,SchemDB.COL_MAIL_ALUMNO,
                SchemDB.COL_NOTA_ALUMNO,SchemDB.COL_CALIFICADO_ALUMNO,SchemDB.COL_ID_CURSO_ALUMNO);
                try {
                    preparedStatement = connection.prepareStatement(query);
                    preparedStatement.setInt(1, alumno.getId());
                    preparedStatement.setString(2, alumno.getNombre());
                    preparedStatement.setString(3,alumno.getApellido());
                    preparedStatement.setString(4, alumno.getCorreo());
                    preparedStatement.setInt(5,0);
                    preparedStatement.setBoolean(6, false);
                    preparedStatement.setInt(7,alumno.getId_curso());

                    System.out.println("El alumno ha sifo registrado correctamenete");
                    return preparedStatement.executeUpdate();


                }catch (SQLException e ){
                    System.out.println("Hubo un error en el registro de alumno");
                    e.printStackTrace();
                }
                return -1;
    }
    //UPDATE:
    public int calificarAlumno(String correo, int nota,Alumno alumno){
        //establecemos la conexion
        connection = DBConnector.getConnection();
        //query:
        String query = "UPDATE %s SET %s"+ SchemDB.TAB_ALUMNOS + SchemDB.COL_NOTA_ALUMNO;
        try{
            preparedStatement = connection.prepareStatement(query);
            //preparedStatement.setString(1,alumno.setNota(nota));


        }catch (SQLException e ){
            System.out.println("Error en la calificacion de alumno");
            e.printStackTrace();

        }
        return 1;
    }

    //READ
    public boolean leerAlumno (boolean calificado){
        connection  = DBConnector.getConnection();
        String query = "SELECT * FROM " + SchemDB.COL_ID_ALUMNO;
        try {
            preparedStatement = connection.prepareStatement(query);
        }catch (SQLException e ){
            System.out.println("Hubo un erro en la lectura de alumno");
            e.printStackTrace();
        }
        return false;
    }

}
