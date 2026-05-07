package DBconnector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnector {
    private static Connection connection;



    //get connectio

    public static Connection getConnection(){
        if (connection == null){
            createConnection();
        }
        return connection;
    }

    private static void createConnection(){
        //user pass root dbname
        String user = "root";
        String pass = "0101";
        String host = "127.0.0.1:3306";
        String dbName = "products";

        String urlConnection =String.format("jdbc:mysql://%s/%s",host,dbName);
        try{
            connection = DriverManager.getConnection(urlConnection,user,pass);

        }catch (SQLException e ){
            System.out.println("Error en la conexion a bbdd");
            e.printStackTrace();

        }
    }

    private static void closeConnection(){
        try {
            if (connection != null) {
                connection.close();
            }
        }catch (SQLException e ){
            System.out.println("Erro en el cerrado de la conexion");
            e.printStackTrace();
        }
    }
}
