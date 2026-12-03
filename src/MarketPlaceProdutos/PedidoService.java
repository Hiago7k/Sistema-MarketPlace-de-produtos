package MarketPlaceProdutos;

import java.util.LinkedList;

public class PedidoService {
    private static LinkedList<Pedido> pedidos = new LinkedList<>();


    public static void salvarPedido(Pedido pedido){
        System.out.printf("salvando o Pedido do %s%n", pedido.getCliente().getNome());
        pedidos.add(pedido);
    }

    public static void listarPedidoDoCliente(Cliente cliente){
        if (pedidos.isEmpty()){
            System.out.printf("Sem pedidos%n");
            return;
        }

        for (Pedido p : pedidos){
            if (cliente.equals(p.getCliente())){
                System.out.printf("Achei sues pedidos%n");
                System.out.printf("%s", p);

            }
        }

    }
}
