package controller;

import dao.UserDAO;
import model.User;

public class TiendaController {
    private UserDAO userDAO;
    public TiendaController(){
        userDAO = new UserDAO();

    }
    public void signInUser(User user){
        //logica de negocio
        userDAO.insertUser(user);
        //Dar de alta a user
        //Mandarle correoc de bienvenida
        //Activar caracteristica de 1ra compra

    }


}
