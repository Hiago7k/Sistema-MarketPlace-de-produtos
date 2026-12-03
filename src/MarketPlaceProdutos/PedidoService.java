package MarketPlaceProdutos;

import java.util.LinkedList;

public class PedidoService {
    private static LinkedList<Pedido> pedidos = new LinkedList<>();


    public static void salvarPedido(Produto produto, Cliente cliente){

        ItemPedido itemPedido = new ItemPedido(produto.getPreco(), produto.getDescricao());
        Pedido pedido = new Pedido(itemPedido, cliente);

        System.out.printf("salvando o Pedido do %s%n", pedido.getCliente().getNome());
        pedidos.add(pedido);
    }

    public static void listarPedidoDoCliente(Cliente cliente){
        int contador = 0;
        if (pedidos.isEmpty()){
            System.out.printf("Você não possui nenhum pedidos%n");
            return;
        }

        for (Pedido p : pedidos){
            if (cliente.equals(p.getCliente())){
                System.out.printf("%s", p);
            }else {
                contador++;
            }
        }

        if (contador == pedidos.size()){
            System.out.printf("Você não possui nenhum pedido%n");
        }

    }
}
