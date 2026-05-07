import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import model.Pedido;

import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Restaurante {
    private double caja;
    private String nif,nombre;
    private ArrayList<Pedido> pedidos;
    boolean pedidoActivo;

    public void agregarPedido(Pedido pedido){
        pedidoActivo = false;
        for (Pedido p:pedidos){
            if (!p.isEstado()&&p.getCliente().getDni().equals(pedido.getCliente().getDni())){
                pedidoActivo = true;
                break;
            }

            if (pedidoActivo){
                System.out.println("El cliente ya tiene pedido activo!");
            }
        }

    }
    public void cobrarPedido(String dni){
        Pedido cobrarPedido = null;
        for (Pedido p:pedidos){
            if (p.isEstado() && p.getCliente().getDni().equals(dni)){
                cobrarPedido = p;
                break;
            }
        }
        if (cobrarPedido==null){
            System.out.println("No hay pedido por este dni");
                return;
        }
        cobrarPedido.setEstado(true);
        caja+= cobrarPedido.getCuenta();

        System.out.println("FACTURA: ");
        System.out.println("REstaurante : "+nombre+"NIF "+nif);
        cobrarPedido.listarDatos();

    }
}
