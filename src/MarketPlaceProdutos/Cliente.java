package MarketPlaceProdutos;

public class Cliente {
    private static int incremento;
    private int id;
    private String nome;
    private String cpf;
    private double saldo;

    public Cliente(String nome, String cpf, double saldo) {
        this.nome = nome;
        this.cpf = cpf;
        this.saldo = saldo;
        this.id = ++incremento;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return String.format("ID %d -> %s | CPF %s | Saldo R$%.2f",
                this.getId(),
                this.getNome(),
                this.getCpf(),
                this.getSaldo()
        );
    }
}
