package MarketPlaceProdutos;

import java.time.OffsetDateTime;

public class Pedido {
    private double totalPedido;
    private double qtdItens;
    private OffsetDateTime dataDopedido;
    private ItemPedido itemPedido;
    private Cliente cliente;


    public Pedido(ItemPedido itemPedido, Cliente cliente) {
        this.qtdItens = qtdItens;
        this.itemPedido = itemPedido;
        this.cliente = cliente;
        this.dataDopedido = OffsetDateTime.now();
    }

    public double getTotalPedido() {
        return totalPedido;
    }

    public double getQtdItens() {
        return qtdItens;
    }

    public OffsetDateTime getDataDopedido() {
        return dataDopedido;
    }

    public ItemPedido getItemPedido() {
        return itemPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public String toString() {
        return String.format("Exibindo Pedidos de: %s | produtos %s%n",
                this.getCliente().getNome(),
                this.getItemPedido().toString());
    }
}