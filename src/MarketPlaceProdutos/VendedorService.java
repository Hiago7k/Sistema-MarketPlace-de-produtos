package MarketPlaceProdutos;

import java.util.LinkedList;

public class VendedorService {
    private static LinkedList<Vendedor> vendedores = new LinkedList<>();

    public static void cadastrarVendedor(String nome, String CNPJ) {
        if (nome == null || nome.isEmpty()) {
            System.out.printf("Nome invalido!%n");
            return;
        }
        if (CNPJ == null || CNPJ.isEmpty()) {
            System.out.printf("CNPJ Invalido!%n");
            return;
        }

        Vendedor vendedor = new Vendedor(nome, CNPJ);
        System.out.printf("****************************************************************%n");
        System.out.printf("Cadastrando realizado  do Vendedor %s%n", vendedor.toString());
        System.out.printf("****************************************************************%n");

        vendedores.add(vendedor);
    }


    public static void listarVendedores() {
        if (vendedores.isEmpty()) {
            System.out.printf("Nenhum vendedor cadastrado no sistema%n");
            return;
        }

        for (Vendedor v : vendedores) {
            System.out.printf("%s ", v.toString());
        }

    }

}
