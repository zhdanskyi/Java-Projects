package modelDTO;

import DBconnector.DBconnector;
import model.Producto;
import utils.SchemDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class productoDTO {
    //creamos lo mismo que en el dbconnectro
    private Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;
    private Statement statement;

    //LOS METODOS SON PUBLIC INT EN MYSQL

    public int addProducto(Producto producto) {
        //producto DTO -> Producto
        //Creacion de conexion
        connection = DBconnector.getConnection();
        //creacion de la query a BD
        String query = String.format("INSERT INTO %s (%s,%s,%s,%s) VALUES (?,?,?,?)",
                SchemDB.TAB_NAME,SchemDB.COL_ID,SchemDB.COL_NAME,SchemDB.COL_PRICE,SchemDB.COL_DESCRIPTION);
        //prepared statemen despues de insetar las columas y tabla a query
        try {
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, producto.getId_producto());
            preparedStatement.setString(2, producto.getNombre());
            preparedStatement.setInt(3, producto.getPrecio());
            preparedStatement.setString(4, producto.getDescripcion());

            //hacer obligatoriamente un return
            return preparedStatement.executeUpdate();
        }catch (SQLException e ){
            System.out.println("error al anadir producto");
            e.printStackTrace();

        }
        return -1;
    }
    //creacion si la tabla es vacia para la gestion correcta de api y base de datos:
    //obligatoiamente tiene que ser BOOLEAN para devolver tru o false
    public boolean isVacia(){
    //creamos la query
        String query = "SELECT COUNT(*) FROM " + SchemDB.TAB_NAME;

        //establecemos la conexion a bd
        try{
            Connection conn = DBconnector.getConnection();
            Statement st = conn.createStatement();
            ResultSet  rs = st.executeQuery(query);

            if (rs.next()){
                int cantidad = rs.getInt(1);
                return  cantidad == 0; //si hay 0 productos devuelve true(1)
            }

        }catch (SQLException e){
            System.out.println("se produjo un error en la establecion de la conexion");
            e.printStackTrace();
        }
        return  false;
    }

    //LEER todos los productos

    public List<Producto> getAllProductos(){
        List<Producto>  lista = new ArrayList<>();
        String query = "SELECT * FROM " + SchemDB.TAB_NAME;

        try{
            Connection con = DBconnector.getConnection();
            Statement stat = con.createStatement();
            ResultSet set  = stat.executeQuery(query);

            while (set.next()){
                Producto p =new Producto (
                        set.getInt(SchemDB.COL_ID),
                        set.getString(SchemDB.COL_NAME),
                        set.getInt(SchemDB.COL_PRICE),
                        set.getString(SchemDB.COL_DESCRIPTION)

                        );
                lista.add(p);

            }
        }catch (SQLException e ){
            System.out.println("Se produjo un erron el la la obtencion de productos");
            e.printStackTrace();
        }
        return lista;
    }
    public Producto getProductById(int id){
        //QUERY
        String query = "SELECT * FROM " + SchemDB.TAB_NAME + "WHERE " + SchemDB.COL_ID;
        Producto producto = null;
        //CONEXION
        try {
            Connection connec = DBconnector.getConnection();
            PreparedStatement prst = connec.prepareStatement(query);

            prst.setInt(1,id);

            ResultSet resultSet1 = prst.executeQuery();
            if (resultSet1.next()){
                producto = new Producto(
                        resultSet1.getInt(SchemDB.COL_ID),
                        resultSet1.getString(SchemDB.COL_NAME),
                        resultSet1.getInt(SchemDB.COL_PRICE),
                        resultSet1.getString(SchemDB.COL_DESCRIPTION));


            }


        }catch (SQLException e ){
            System.out.println("Error rn obtencion de producto por id");
            e.printStackTrace();
        }
        return producto;

    }
    //update

    public boolean updateProducto(Producto p){
        String query = String.format("UPDATE %s SET %s=?,%s=?,%s=? WHERE %s=?",
                SchemDB.TAB_NAME,SchemDB.COL_NAME,SchemDB.COL_PRICE,SchemDB.COL_DESCRIPTION,
                SchemDB.COL_ID
        );
        try{
            connection = DBconnector.getConnection();
            preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1,p.getNombre());
            preparedStatement.setInt(2,p.getPrecio());
            preparedStatement.setString(3,p.getDescripcion());
            preparedStatement.setInt(4,p.getId_producto());

            return preparedStatement.executeUpdate() > 0;
        }catch (SQLException e ){
            System.out.println("Error en la actualizacion del producto");
            e.printStackTrace();
        }
        return false;

    }

    //delete producto por ID

    public boolean deleteProduct(int id){
        String query = "DELETE FROM " + SchemDB.TAB_NAME + "WHERE" + SchemDB.COL_ID;
        try{
            connection = DBconnector.getConnection();
            preparedStatement = connection.prepareStatement(query);

            preparedStatement.setInt(1,id);
            return preparedStatement.executeUpdate() > 1;
        }catch (SQLException e ){
            System.out.println("Se produjo un error en la eliminacion de producto por ID");
            e.printStackTrace();
            return false;
        }

    }


}
