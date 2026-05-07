package DBConnector;

import java.sql.*;

public class DBConnector {

    //los metodos de abrir/cerrar son PRIVATE STATIC VOID
    //atributos para la conexion
    private static Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;


    //get  conexion
    public static Connection getConnection(){
        if (connection == null){
            createConnection();
        }
        return connection;
    }

    //creacion de la conexion PRIVATE
    private static void createConnection(){
        //user,pass,host,dbname
        String user = "root";
        String pass = "0101";   // se podnra a root el user y pass
        String host = "127.0.0.1:3306";
        String dbName ="calificaciones";

        //url para la conexion:
        String urlConnection = String.format("jdbc:mysql://%s/%s",host,dbName);
        try{
            connection = DriverManager.getConnection(urlConnection,user,pass);
        }catch (SQLException e ){
            System.out.println("Se ha producido un error en la conexio a base de datos");
            e.printStackTrace();
        }
    }
}
