package dto;

import dbconnector.DBConnector;
import model.Perfil;
import utils.SchemDB;
import java.sql.*;

public class perfilDTO {
    private Connection connection;
    private PreparedStatement preparedStatement;

    public int addPerfil(Perfil perfil) throws SQLException {
        connection = DBConnector.getConnection();
        String query = String.format("INSERT INTO %s (%s, %s) VALUES (?, ?)",
                SchemDB.TAB_PROFILES, "id", SchemDB.COL_PERFIL_NAME);
        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, perfil.getId_perfil());
        preparedStatement.setString(2, perfil.getNombre());
        return preparedStatement.executeUpdate();
    }
}