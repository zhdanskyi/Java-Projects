package DBconnector;

import java.sql.*;

public class DBconnector {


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
        String pass = "0101";
        String host = "127.0.0.1:3306";
        String dbName ="products";

        //url para la conexion:
        String urlConnection = String.format("jdbc:mysql://%s/%s",host,dbName);
        try{
            connection = DriverManager.getConnection(urlConnection,user,pass);
        }catch (SQLException e ){
            System.out.println("Se ha producido un error en la conexio a base de datos");
            e.printStackTrace();
        }
    }
    //Cerrado de conexion:

    public static void closeConnection(){
        if (connection!=null){
            try{
                connection.close();
            }catch (SQLException e ){
                System.out.println("Error en el cerrado de conexion");
                e.printStackTrace();
            }
        }
    }


}
