package MarketPlaceProdutos;

import java.util.LinkedList;

public class ClienteService {
    private static LinkedList<Cliente> clientes = new LinkedList<>();

    public static void cadastroCliente(String nome, String CPF, double saldo) {
        if (nome == null || nome.isEmpty()) {
            System.out.printf("Nome invalido!%n");
            return;
        }
        if (CPF == null || CPF.isEmpty()) {
            System.out.printf("CPF invalido!%n");
            return;
        }
        if (saldo <= 0) {
            System.out.printf("Saldo inválido%n");
            return;
        }

        Cliente cliente = new Cliente(nome, CPF, saldo);
        System.out.printf("-------------------------------------------------------------------------------%n");
        System.out.printf("Cadastrando o cliente %s%n", cliente.toString());
        System.out.printf("-------------------------------------------------------------------------------%n");
        clientes.add(cliente);
    }

    public static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.printf("Nenhum cliente cadastrado!%n");
            return;
        }

        for (Cliente c : clientes) {
            System.out.printf("%s%n", c.toString());
        }
    }

    public static Cliente buscarClienteId(int id) {
        if (clientes.isEmpty()) {
            System.out.printf("Nenhum cliente cadastrado!%n");
            return null;
        }

        for (Cliente c : clientes) {
            if (id == c.getId()) {
                return c;
            }
        }

        return null;
    }

    public static void dadosMockCliente() {
        clientes.add(new Cliente("Rafael Silva", "382.232.634-23", 2000));
        clientes.add(new Cliente("Bernado Siqueira", "945.294.598-834", 300));
        clientes.add(new Cliente("Rafaela Santos", "654.233.854-123", 5000));
        clientes.add(new Cliente("Bruno Amaral", "742.633.731-484", 0));
    }
}
