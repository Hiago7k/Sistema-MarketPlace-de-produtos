package MarketPlaceProdutos;

import java.time.OffsetDateTime;
import java.util.LinkedList;

public class ItemPedido {
   private  static int incremento = 754;
    private double valorNaHora;
    private String descricao;
    private int codigo;
    private OffsetDateTime hora;


    public ItemPedido(double valorNaHora) {
        this.valorNaHora = valorNaHora;
        this.codigo = ++incremento;
        this.hora = OffsetDateTime.now();
    }
}
