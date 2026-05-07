package modelDTO;

import DBconnector.DBconnector;
import model.Producto;
import utils.SchemDB;

import java.sql.*;

public class ProductoDTO {
    private Connection connection;
    private Statement statement;
    private ResultSet resultSet;
    private PreparedStatement preparedStatement;

    //metodos publicos int

    public int addProducto(Producto producto){
        connection = DBconnector.getConnection();

        String query = String.format("INSERT INTO %s (%s,%s,%s,%s) VALUES (?,?,?,?)",
                SchemDB.TAB_NAME,SchemDB.COL_ID,SchemDB.COL_NAME,SchemDB.COL_PRICE,SchemDB.COL_DESCRIPTION);


        try{
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,producto.getId_producto());
            preparedStatement.setString(2,producto.getNombre());
            preparedStatement.setInt(3,producto.getPrecio());
            preparedStatement.setString(4,producto.getDescripcion());

            return preparedStatement.executeUpdate();
        }catch (Exception e ){
            System.out.println("error al anadir producto");
            e.printStackTrace();
        }
        return -1;
    }

    public boolean isVacia(){
        String query = "SELECT COUNT(*) FROM" + SchemDB.TAB_NAME;
        try {
            connection = DBconnector.getConnection();
            statement = connection.createStatement();
            resultSet = preparedStatement.executeQuery(query);

            if (resultSet.next()){
                int cantidad = resultSet.getInt(1);
                return  cantidad == 0;

            }
        }catch (SQLException e ){
            System.out.println("Erro en la valdiacion del estado de la tabla");
            e.printStackTrace();
        }
        return false;

    }

}
