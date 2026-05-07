import model.Cliente;
import model.Pedido;
import model.Producto;

public class Main {
    public static void main(String[] args) {
        //RESTAURANTE
        Restaurante restaurante = new Restaurante();
        restaurante.setNombre("GALICIA");
        restaurante.setNif("1234A");
        restaurante.setCaja(0);
        //CLIENTES (3)
        Cliente cliente1 = new Cliente("Pedro","DNI1");
        Cliente cliente2 = new Cliente("Sanchez","DNI2");
        Cliente cliente3 = new Cliente("Pedorra","DNI3");
        //PRODUCTOS (3)
        Producto producto1 = new Producto("Coca-Cola",2);
        Producto producto2 = new Producto("Fanta",5);
        Producto producto3 = new Producto("Cafe",3);
        //PEDIDOS (3)
        Pedido pedido1 = new Pedido(cliente1);
        pedido1.agregarProducto(producto3);
        pedido1.agregarProducto(producto2);

        Pedido pedido2 = new Pedido(cliente2);
        pedido1.agregarProducto(producto2);
        pedido1.agregarProducto(producto2);

        Pedido pedido3 = new Pedido(cliente3);
        pedido1.agregarProducto(producto3);
        pedido1.agregarProducto(producto2);
        //PEDIDOS AL RESTAURANTE
        restaurante.agregarPedido(pedido1);
        restaurante.agregarPedido(pedido2);
        restaurante.agregarPedido(pedido3);
        //COBRAR PEDIDOS

        restaurante.cobrarPedido("DNI1");
        restaurante.cobrarPedido("DNI2");

        //LISTAR PEDIDOS
        System.out.println("TODOS LOS PEDIDOS");
        for (Pedido p : restaurante.getPedidos()) {
            System.out.println("Cliente: " + p.getCliente().getNombre()
                    + " - Cobrado: " + p.isEstado());
            p.listarDatos();
        }







    }
}
