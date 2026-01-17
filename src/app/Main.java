package app;

import model.Pedido;
import model.PedidoComida;
import model.PedidoEncomienda;
import model.PedidoExpress;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PedidoComida pedidoComida = new PedidoComida(1, "Calle 1", 1.5);
        PedidoEncomienda pedidoEncomienda = new PedidoEncomienda(2, "Calle 2", 2.5);
        PedidoExpress pedidoExpress = new PedidoExpress(3, "Calle 3", 3.5);

        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(pedidoComida);
        pedidos.add(pedidoEncomienda);
        pedidos.add(pedidoExpress);

        for(Pedido pedido : pedidos){
            System.out.println();
            pedido.mostrarResumen();
            pedido.calcularTiempoEntrega();
            System.out.println("///////////////////////");
        }
    }
}
