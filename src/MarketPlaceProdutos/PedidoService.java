package MarketPlaceProdutos;

import java.util.LinkedList;

public class PedidoService {
    private static LinkedList<Pedido> pedidos = new LinkedList<>();


    public static void salvarPedido(Produto produto, Cliente cliente){
        // aqui deveria criar um ItemPedido?

        ItemPedido itemPedido = new ItemPedido(produto.getPreco());
        Pedido pedido = new Pedido(itemPedido, cliente);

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
