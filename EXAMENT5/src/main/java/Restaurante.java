import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import model.Pedido;

import java.util.ArrayList;

@Data
@AllArgsConstructor
public class Restaurante {

    private ArrayList<Pedido> pedidos = new ArrayList<>();
    private double caja;
    private String nombre;
    private String nif;

    public Restaurante(){
        pedidos = new ArrayList<>();
    }

    // Agregar pedido: no permitir si el cliente ya tiene uno activo
    public void agregarPedido(Pedido pedido) {
        boolean tieneActivo = false;

        for (Pedido p : pedidos) {
            if (!p.isEstado() &&
                    p.getCliente().getDni().equals(pedido.getCliente().getDni())) {
                tieneActivo = true;
                break;
            }
        }

        if (tieneActivo) {
            System.out.println("Error: el cliente ya tiene pedido activo!");
        } else {
            pedidos.add(pedido);
            System.out.println("Pedido añadido correctamente!");
        }
    }

    // Cobrar pedido por dni
    public void cobrarPedido(String dni) {
        Pedido pedidoCobrar = null;

        for (Pedido p : pedidos) {
            if (!p.isEstado() &&
                    p.getCliente().getDni().equals(dni)) {
                pedidoCobrar = p;
                break;
            }
        }

        if (pedidoCobrar == null) {
            System.out.println("Error: no hay pedido para este dni");
            return;
        }

        pedidoCobrar.setEstado(true);
        caja += pedidoCobrar.getCuenta();

        System.out.println("===== FACTURA =====");
        System.out.println("Restaurante " + nombre + " - NIF: " + nif);
        pedidoCobrar.listarProductos();
        System.out.println("===================");
    }
}
