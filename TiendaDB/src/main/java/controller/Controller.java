package controller;

import dto.perfilDTO;
import dto.usuarioDTO;
import dto.productoDTO;
import dto.carritoDTO;
import model.Perfil;
import model.Usuario;
import java.sql.SQLException;

public class Controller {
    private perfilDTO perfilDTO;
    private usuarioDTO usuarioDTO;
    private productoDTO productoDTO;
    private carritoDTO carritoDTO;

    public Controller(){
        this.perfilDTO = new perfilDTO();
        this.usuarioDTO = new usuarioDTO();
        this.productoDTO = new productoDTO();
        this.carritoDTO = new carritoDTO();
    }

    public Usuario iniciarSesion(String mail, String pass) {
        try {
            return usuarioDTO.login(mail, pass);
        } catch (SQLException e) {
            System.out.println("error en el login");
            return null;
        }
    }

    public void registrarUsuario(Usuario usuario){
        try{
            usuarioDTO.addUsuario(usuario);
            System.out.println("usuario registrado");
        } catch (SQLException e) {
            System.out.println("error: usuario duplicado");
        }
    }

    public void registrarPerfil(Perfil perfil){
        try{
            perfilDTO.addPerfil(perfil);
        } catch (SQLException e) {
            System.out.println("error: perfil duplicado");
        }
    }

    public void cambiarPassword(int id, String pass) {
        try {
            usuarioDTO.updatePass(id, pass);
            System.out.println("password actualizada");
        } catch (SQLException e) {
            System.out.println("error al cambiar password");
        }
    }

    public void comprar(int idC, int idP) {
        try {
            carritoDTO.addProductoCarrito(idC, idP);
            System.out.println("producto anadido al carrito");
        } catch (SQLException e) {
            System.out.println("error en la compra");
        }
    }

    public void verCarrito(int id) {
        try {
            carritoDTO.mostrarCarrito(id);
            carritoDTO.verTotal(id);
        } catch (SQLException e) {
            System.out.println("error al mostrar carrito");
        }
    }

    public void vaciarTodo() {
        try {
            productoDTO.vaciarProductos();
            carritoDTO.vaciarCarrito();
            System.out.println("tablas vaciadas");
        } catch (SQLException e) {
            System.out.println("error al vaciar");
        }
    }
}