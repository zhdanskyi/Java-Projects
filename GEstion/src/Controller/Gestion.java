package Controller;

import java.util.ArrayList;
import java.util.HashMap;

public class Gestion {
    private HashMap<Integer, Object[]> pedidos;


    private int caja;
    private int id;

    //precios de tamano:

    private final int precio_s = 5;
    private final int precio_m = 10;
    private final int precio_xl = 15;

    //precio de los ingredientes:

    private final int precio_carne = 5;
    private final int precio_queso = 4;
    private final int precio_tomate = 2;
    private final int precio_salsa = 3;
    private final int precio_chorizo = 3;

    //creacion de controller:

    public Gestion(){
        pedidos = new HashMap<>();
        caja = 0;
        id = 1;  // asignamos el id al 1,para que no empiece desde cero
    }

    //creacin de pizza :

    public void crearPizza(String nombre,String tamano,String ingredientes,int id){
        //validar el tamano:

        if (!tamano.equals("S") && !tamano.equals("M") && !tamano.equals("XL")) {
            System.out.println("Tamano no valido, intente de nuevo");
        }
    }

    //calculamos el precio :


    public void calcularPrecioPizza(String nombre,String tamano, String ingredientes[], int precio){
        //creamos nuevo objeto para poder rellenarlo:



        Object[] pedido = new Object[4];
        pedido[0] = nombre;
        pedido[1] = tamano;
        pedido[2] = ingredientes;
        pedido[3] = precio;

        System.out.println("Pedido creado!");
        System.out.println("ID de pedido: " + id);
        System.out.println("Cliente: " + nombre);
        System.out.println("Tamano: " + tamano);
        System.out.println("Precio: " + precio);


        pedidos.put(id,pedido);

        System.out.println("Pedido creado!");
        System.out.println("ID de pedido: "+pedido);
        System.out.println("Cliente: "+nombre);
        System.out.println("Tamano: "+tamano);
        System.out.println("Precio : "+precio);


        id++;
    }

    //calculamos el precio:


    public int calcularPrecioIngredientes(String tamano, String ingredientes){
        int precioTotal = 0;

        // precio por tamano(asigancion)

        switch (tamano){
            case "S" ->{
                precioTotal += precio_s;
            }
            case "M" ->{
                precioTotal += precio_m;
            }
            case "XL" ->{
                precioTotal += precio_xl;
            }
        }
        // precio por ingredientes(asignacion) :

        switch (ingredientes){
            case "Carne" ->{
                precioTotal += precio_carne;
            }
            case "Queso" ->{
                precioTotal += precio_queso;
            }
            case "Tomate" -> {
                precioTotal += precio_tomate;
            }
            case "Salsa" ->{
                precioTotal =+ precio_salsa;

            }
            case "Chorizo" ->{
                precioTotal =+ precio_chorizo;
            }
        }
        return precioTotal;
    }


    //servir pedido:

    public void servirPedido(int id){
        Object[] pedido = pedidos.remove(id);

        if (pedido==null){
            System.out.println("Pedido no encontrado");
        }else  {
            int precio = (int)pedido[3];
            caja+=precio;
            System.out.println("Pedido : "+pedido);
            System.out.println("El precio es de: "+precio);
            System.out.println("Total en caja: "+caja);
        }

    }








}
