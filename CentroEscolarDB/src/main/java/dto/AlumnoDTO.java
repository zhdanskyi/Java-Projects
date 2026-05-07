package dto;

import database.DBConnector;
import model.Alumno;
import utils.SchemDB;

import java.sql.*;

public class AlumnoDTO {
    //CRUD
    //create
    //read
    //update
    //delete
    private Connection connection;
    private Statement statement;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    //anadir usuario a la base d datos


    public  boolean addUser(Alumno alumno) throws SQLException {
        connection = DBConnector.getConnection();

        statement = connection.createStatement();

        String query = String.format("INSERT INTO %s (%s,%s,%s,%s) "+ "VALUES ('%s', '%s','%s','%d')",
                SchemDB.TAB_USER,
                SchemDB.COL_NAME, SchemDB.COL_SURNAME,SchemDB.COL_MAIL, SchemDB.COL_PHONE,
                alumno.getNombre(),alumno.getApellido(),alumno.getCorreo(),alumno.getTelefono());
        Boolean resultado = statement.execute(query);
        return  resultado;
    }

    public int addUserPS(Alumno alumno){
        connection = DBConnector.getConnection();
        //creamos la query

        String query = String.format("INSERT INTO %s (%s,%s,%s,%s,%s) "+
                "VALUES (?,?,?,?,?)",
                SchemDB.TAB_USER,
                SchemDB.COL_NAME,SchemDB.COL_SURNAME,SchemDB.COL_MAIL,SchemDB.COL_PHONE,SchemDB.COL_LOCATE
        );
        try{
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,alumno.getNombre());
            preparedStatement.setString(2, alumno.getApellido());
            preparedStatement.setString(3, alumno.getCorreo());
            preparedStatement.setString(4,alumno.getTelefono());
            preparedStatement.setString(5, alumno.getLocalidad());
            return preparedStatement.executeUpdate();
        }catch (SQLException e ){
           e.printStackTrace();
        }
        return -1;


    }

    public void mostrarAlumnos() {
        connection = DBConnector.getConnection();
        // La consulta SQL para traer TODOS los registros de la tabla
        String query = String.format("SELECT * FROM %s", SchemDB.TAB_USER);

        try {
            statement = connection.createStatement();
            // executeQuery se usa para leer datos (SELECT), a diferencia de executeUpdate que es para escribir/modificar
            resultSet = statement.executeQuery(query);

            System.out.println("\n--- LISTA DE ALUMNOS EN LA BASE DE DATOS ---");

            // El bucle while recorre la tabla: "Mientras haya una fila siguiente, entra y lee"
            while (resultSet.next()) {
                // Extraemos cada dato por el nombre exacto de la columna
                int id = resultSet.getInt(SchemDB.COL_ID);
                String nombre = resultSet.getString(SchemDB.COL_NAME);
                String apellido = resultSet.getString(SchemDB.COL_SURNAME);
                String correo = resultSet.getString(SchemDB.COL_MAIL);
                String telefono = resultSet.getString(SchemDB.COL_PHONE);

                // Lo imprimimos formateado en la consola
                System.out.printf("ID: %d | Alumno: %s %s | Correo: %s | Teléfono: %s%n",
                        id, nombre, apellido, correo, telefono);
            }
            System.out.println("--------------------------------------------\n");

        } catch (SQLException e) {
            System.err.println(" Error al recuperar los alumnos de la base de datos.");
            e.printStackTrace(); // Ya sabes, esto NUNCA se quita.
        }
    }


    public int deleteFromLocation(String localidad){
        connection = DBConnector.getConnection();
        String query = String.format("DELETE FROM %s WHERE %s = ?",
          SchemDB.TAB_USER,SchemDB.COL_LOCATE);

        try {
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,localidad);

            int rows = preparedStatement.executeUpdate();
            System.out.println("el numer o de registros borados es de : "+rows);

            preparedStatement.executeUpdate();
            return rows;
        }catch (SQLException e){
            System.out.println("Query esta mal");
            e.printStackTrace();
        }
        return -1;

    }



    //TODO:
    //SISTEMA DE LOGIN,roles:admin profe
}
