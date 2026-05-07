package dto;

import APIcontoller.APIcontroller;
import dbconnector.DBConnector;
import model.Productos;
import org.json.JSONArray;
import org.json.JSONObject;
import utils.SchemDB;

import java.sql.*;

public class productoDTO {
    private Connection connection;
    private Statement statement;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;


    public boolean importarSiVacio(){
        String queryCheck = "SELECT COUNT(*) FROM producto";

        try{
            Connection conn = DBConnector.getConnection();
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery(queryCheck);
            if (rs.next() && rs.getInt(1)== 0){
                System.out.println("Importacion . . .");

                APIcontroller apIcontroller = new APIcontroller();
                String jsonResponse = apIcontroller.accesoDatos("https://dummyjson.com/products");

                JSONObject root = new JSONObject(jsonResponse);
                JSONArray jsonArray = root.getJSONArray("products");

                String sqlInsert = "INSERT INTO producto (id_producto, nombre, precio, descripcion) VALUES (?, ?, ?, ?)";
                PreparedStatement pstm = conn.prepareStatement(sqlInsert);

                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    pstm.setInt(1, obj.getInt("id"));
                    pstm.setString(2, obj.getString("title"));
                    pstm.setInt(3, (int) obj.getDouble("price"));
                    pstm.setString(4, obj.getString("description"));
                    pstm.executeUpdate();

                    System.out.println("Importacion exitosa");
                }
                return true;
            }else {
                System.out.println("La tabla ya contiene datos.No se ha podido realizar importacion");
            }

        }catch (Exception e ){
            e.printStackTrace();
        }
        return false;
    }


    public int addProducto(Productos productos) throws SQLException {
        connection = DBConnector.getConnection();

        String query = String.format("INSERT INTO %s (%s, %s, %s, %s) VALUES (?, ?, ?, ?)",
                SchemDB.TAB_PRODUCT,
                SchemDB.COL_ID, SchemDB.COL_NAME, SchemDB.COL_PRICE, SchemDB.COL_DESCRIPTION);

        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, productos.getId());
        preparedStatement.setString(2, productos.getTitle());
        preparedStatement.setInt(3, productos.getPrice());
        preparedStatement.setString(4, productos.getDescription());

        return preparedStatement.executeUpdate();
    }
    public void vaciarProductos() throws SQLException {
        connection = DBConnector.getConnection();
        String query = "DELETE FROM productos";
        Statement st = connection.createStatement();
        st.executeUpdate(query);
        st.close();
    }

}