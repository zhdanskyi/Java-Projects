package dto;

import dbconnector.DBConnector;
import utils.SchemDB;
import java.sql.*;

public class carritoDTO {
    private Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    public void addProductoCarrito(int idCliente, int idProducto) throws SQLException {
        connection = DBConnector.getConnection();
        String query = "INSERT INTO carrito (id_cliente, id_producto, cantidad) VALUES (?, ?, 1)";
        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, idCliente);
        preparedStatement.setInt(2, idProducto);
        preparedStatement.executeUpdate();
    }

    public void mostrarCarrito(int idCliente) throws SQLException {
        connection = DBConnector.getConnection();
        String query = "SELECT p.* FROM carrito c JOIN productos p ON c.id_producto = p.id WHERE c.id_cliente = ?";
        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, idCliente);
        resultSet = preparedStatement.executeQuery();
        while (resultSet.next()) {
            System.out.println("Producto: " + resultSet.getString("nombre") + " - Precio: " + resultSet.getInt("precio"));
        }
    }

    public void verTotal(int idCliente) throws SQLException {
        connection = DBConnector.getConnection();
        String query = "SELECT SUM(p.precio) AS total FROM carrito c JOIN productos p ON c.id_producto = p.id WHERE c.id_cliente = ?";
        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, idCliente);
        resultSet = preparedStatement.executeQuery();
        if (resultSet.next()) {
            System.out.println("Total de la compra: " + resultSet.getInt("total"));
        }
    }

    public void vaciarCarrito() throws SQLException {
        connection = DBConnector.getConnection();
        connection.createStatement().execute("DELETE FROM carrito");
    }
}