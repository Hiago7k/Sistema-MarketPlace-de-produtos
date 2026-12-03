package MarketPlaceProdutos;

import java.time.OffsetDateTime;
import java.util.LinkedList;

public class ItemPedido {
   private  static int incremento = 754;
    private double valorNaHora;
    private String descricao;
    private int codigo;
    private OffsetDateTime hora;


    public ItemPedido(double valorNaHora, String descricao) {
        this.valorNaHora = valorNaHora;
        this.codigo = ++incremento;
        this.descricao = descricao;
        this.hora = OffsetDateTime.now();
    }

    public double getValorNaHora() {
        return valorNaHora;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getCodigo() {
        return codigo;
    }

    public OffsetDateTime getHora() {
        return hora;
    }

    @Override
    public String toString() {
        return String.format("[código %d | %s |Valor  R$ %.2f]",
                this.getCodigo(),
                this.getDescricao(),
                this.getValorNaHora()
        );
    }
}
