package utils;

public interface SchemDB {
    //COLUMNAS

    //COLUMNA:usuarios
    String COL_ID = "id";
    String COL_NAME = "nombre";
    String COL_SURNAME = "apellidos";
    String COL_MAIL = "correo";
    String COL_PASS = "pass";
    String COL_PROFILE_ID = "id_perfil";
    //COLUMNA:carrito
    String COL_CLIENT_ID = "id_cliente";
    String COL_ID_CART_PRODUCT = "id_producto";
    //COLUMNA:producto
    String COL_ID_PRODUCT = "id";
    String COL_DESCRIPTION = "descripcion";
    String COL_PRICE = "precio";
    //COLUMNA:perfiles
    String COL_ID_PROFILE = "id";
    String COL_PERFIL_NAME = "nombre";


    //TABLAS
    String TAB_USERS = "usuarios";
    String TAB_CART = "carrito";
    String TAB_PRODUCT = "productos";
    String TAB_PROFILES = "perfiles";


}
