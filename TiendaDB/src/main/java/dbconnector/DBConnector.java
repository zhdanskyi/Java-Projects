package dbconnector;

import APIcontoller.APIcontroller;
import org.json.JSONArray;
import org.json.JSONObject;

import java.sql.*;

public class DBConnector {

    //importar conexion
    private static Connection connection;

    //Conectar dbconnector a conexion


    //primero va la clase publica,se conectara a la privada
    public static Connection getConnection(){
        //crearla conexion si es nula o no existe
        if (connection == null ){
            createConnection();
        }
        return connection;
    }

    private static void createConnection(){
        //Creacion de conexion
        String user = "root";
        String pass = "0101";
        String host = "127.0.0.1:3306";
        String dbName = "compras_ces";
        String urlConnection = String.format("jdbc:mysql://%s/%s",host,dbName);
        try{
            connection = DriverManager.getConnection(urlConnection,user,pass);
        } catch (SQLException e) {
            System.out.println("Error en la conexion a la base de datos");
            e.printStackTrace();
        }
    }

    public static void closeConnection(){
        if (connection!=null){
            try{
                connection.close();
            }catch (SQLException e ){
                System.out.println("Conexion cerrada");
                e.printStackTrace();
            }
        }
    }
    public void importarSiVacio() {
        String queryCheck = "SELECT COUNT(*) FROM producto";

        try (Connection conn = DBConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(queryCheck)) {

            if (rs.next() && rs.getInt(1) == 0) {
                System.out.println("Importacion . . .");

                APIcontroller api = new APIcontroller();
                String jsonResponse = api.accesoDatos("https://dummyjson.com/products");

                JSONArray jsonArray = new JSONArray(jsonResponse);

                String sqlInsert = "INSERroT INTO producto (id_producto, nombre, descripcion) VALUES (?, ?, ?)";
                PreparedStatement pstm = conn.prepareStatement(sqlInsert);

                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    pstm.setInt(1, obj.getInt("id"));
                    pstm.setString(2, obj.getString("title")); // El nombre en la API puede ser "title"
                    pstm.setString(3, obj.getString("description"));

                    pstm.executeUpdate();
                }
                System.out.println("Se han importado los datlos correctamenete");
            } else {
                System.out.println("Tabla ya tiene datos.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

}
}