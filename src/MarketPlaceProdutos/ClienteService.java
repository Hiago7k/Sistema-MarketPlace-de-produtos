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
}
