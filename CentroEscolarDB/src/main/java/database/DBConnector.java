package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnector {
    //DBConnector connection
    private static Connection connection;

    //DBConnector get connection
    public static Connection getConnection(){
        if (connection == null){
            createConnection();


        }
        return  connection;
    }

    private static void createConnection(){
        String user = "root";
        String pass = "0101";
        String host = "127.0.0.1:3306";
        String dbName = "compras_ces";
        String urlConnection = String.format("jdbc:mysql://%s/%s",host,dbName);
        try{
            connection = DriverManager.getConnection(urlConnection,user,pass);
        } catch (SQLException e) {
            System.out.println("Error en la conexion");
            System.out.println(e.getMessage());
        }
    }
    public static void closeConnection(){
        if (connection!=null){
            try{
                connection.close();
            } catch (SQLException e ){
                System.out.println("Error en el cerrado de la conexion");
            }
        }
    }

}
