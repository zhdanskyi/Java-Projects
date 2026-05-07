package dto;

import dbconnector.DBConnector;
import model.Usuario;
import utils.SchemDB;

import java.sql.*;
import java.util.Collections;

public class usuarioDTO {
    //CRUD

    private Statement statement;
    private Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    public  int addUsuario(Usuario usuario)throws SQLException {
        connection = DBConnector.getConnection();

        String query = String.format("INSERT INTO %s (%s,%s,%s,%s,%s,%s)"+
                "VALUES (?,?,?,?,?,?)",
                SchemDB.TAB_USERS,
                SchemDB.COL_ID,SchemDB.COL_NAME,SchemDB.COL_SURNAME,SchemDB.COL_MAIL,SchemDB.COL_PASS,SchemDB.COL_PROFILE_ID);

        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1,usuario.getId());
        preparedStatement.setString(2,usuario.getNombre());
        preparedStatement.setString(3,usuario.getApellido());
        preparedStatement.setString(4,usuario.getCorreo());
        preparedStatement.setString(5,usuario.getPass());
        preparedStatement.setInt(6,usuario.getId_perfil());
        return preparedStatement.executeUpdate();
    }
    public Usuario login(String correo, String pass) throws SQLException {
        connection = DBConnector.getConnection();
        String query = "SELECT * FROM usuarios WHERE correo = ? AND pass = ?";
        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, correo);
        preparedStatement.setString(2, pass);
        resultSet = preparedStatement.executeQuery();
        if (resultSet.next()) {
            return new Usuario(resultSet.getInt("id"), resultSet.getString("nombre"),
                    resultSet.getString("apellidos"), resultSet.getString("correo"),
                    resultSet.getString("pass"), resultSet.getInt("id_perfil"));
        }
        return null;
    }

    public void updatePass(int id, String newPass) throws SQLException {
        connection = DBConnector.getConnection();
        String query = "UPDATE usuarios SET pass = ? WHERE id = ?";
        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, newPass);
        preparedStatement.setInt(2, id);
        preparedStatement.executeUpdate();
    }

}
