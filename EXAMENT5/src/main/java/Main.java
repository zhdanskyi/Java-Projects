import model.Cliente;
import model.Pedido;
import model.Producto;

public class Main {
    public static void main(String[] args) {

        // Restaurante
        Restaurante restaurante = new Restaurante();
        restaurante.setNombre("Restaurante 1");
        restaurante.setNif("1234A");
        restaurante.setCaja(0);

        // Clientes
        Cliente cliente1 = new Cliente("Pedro", "aaa1");
        Cliente cliente2 = new Cliente("Sanchez", "bbb2");
        Cliente cliente3 = new Cliente("Loh", "123123g");

        // Productos
        Producto p1 = new Producto("Coca cola", 2);
        Producto p2 = new Producto("Cafe", 4);
        Producto p3 = new Producto("Postre", 5);

        // Pedidos
        Pedido pedido1 = new Pedido(cliente1);
        pedido1.agregarProducto(p1);
        pedido1.agregarProducto(p2);

        Pedido pedido2 = new Pedido(cliente2);
        pedido2.agregarProducto(p2);
        pedido2.agregarProducto(p3);

        Pedido pedido3 = new Pedido(cliente3);
        pedido3.agregarProducto(p2);
        pedido3.agregarProducto(p1);

        // 1) Añadir pedidos al restaurante
        restaurante.agregarPedido(pedido1);
        restaurante.agregarPedido(pedido2);
        restaurante.agregarPedido(pedido3);

        // 2) Cobrar solo pedidos de cliente1 y cliente2
        restaurante.cobrarPedido("aaa1");
        restaurante.cobrarPedido("bbb2");

        // 3) Mostrar todos los pedidos del restaurante
        System.out.println("TODOS LOS PEDIDOS");
        for (Pedido p : restaurante.getPedidos()) {
            System.out.println("Cliente: " + p.getCliente().getNombre()
                    + " - Cobrado: " + p.isEstado());
            p.listarProductos();
        }

        // 4) Intentar añadir nuevo pedido con cliente3 (tiene uno activo -> error)
        Pedido nuevoPedido3 = new Pedido(cliente3);
        nuevoPedido3.agregarProducto(p1);
        restaurante.agregarPedido(nuevoPedido3);

        // 5) Nuevo pedido para cliente2 (ya ha pagado -> debe aceptar)
        Pedido nuevoPedido2 = new Pedido(cliente2);
        nuevoPedido2.agregarProducto(p3);
        restaurante.agregarPedido(nuevoPedido2);

        // 6) Mostrar valor de la caja
        System.out.println("Caja del restaurante = " + restaurante.getCaja());
    }
}
