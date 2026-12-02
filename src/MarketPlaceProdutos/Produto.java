package MarketPlaceProdutos;

public class Produto {
    private static int incrmeneto = 322;
    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private int estoque;
    private Vendedor vendedorResponsavel;

    public Produto(String nome, String descricao, double preco, int estoque, Vendedor vendedorResponsavel) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
        this.vendedorResponsavel = vendedorResponsavel;
        this.id = ++incrmeneto;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public Vendedor getVendedorResponsavel() {
        return vendedorResponsavel;
    }

    @Override
    public String toString() {
        return String.format("Código %d | %s | Descrição %s | Preço R$ %.2f | Estoque %d | Vendedor %s%n",
                this.getId(),
                this.getNome(),
                this.getDescricao(),
                this.getPreco(),
                this.getEstoque(),
                this.vendedorResponsavel.getNome()
        );
    }
}
