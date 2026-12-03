package MarketPlaceProdutos;

import java.time.OffsetDateTime;

public class Pedido {
    private double totalPedido;
    private double qtdItens;
    private OffsetDateTime dataDopedido;
    private ItemPedido itemPedido;
    private Cliente cliente;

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
}
