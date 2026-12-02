package MarketPlaceProdutos;

public class Vendedor {
    private static int incremento = 1000;
    private int id;
    private String nome;
    private String CNPJ;
    private double caixa;
    private int vendas;

    public Vendedor(String nome, String CNPJ) {
        this.nome = nome;
        this.CNPJ = CNPJ;
        this.id = incremento++;
        this.caixa = 0;
        this.vendas = 0;
    }

    public double getCaixa() {
        return caixa;
    }

    public String getCNPJ() {
        return CNPJ;
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.format("ID %d -> %s | CNPJ %s%n",
                this.getId(),
                this.getNome(),
                this.getCNPJ()
        );
    }
}
