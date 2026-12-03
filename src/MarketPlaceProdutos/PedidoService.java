package MarketPlaceProdutos;

import java.util.LinkedList;

public class PedidoService {
    private static LinkedList<Pedido> pedidos = new LinkedList<>();


    public static void salvarPedido(Pedido pedido){
        System.out.printf("Salvando o Pedido do %s%n", pedido);
        pedidos.add(pedido);
    }
}
