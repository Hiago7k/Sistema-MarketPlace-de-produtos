package MarketPlaceProdutos;

import java.util.LinkedList;

public class ProdutoService {
    private static LinkedList<Produto> produtos = new LinkedList<>();

    public static void cadastrarProduto(String nome, String descricao, double preco, int estoque, int vendedorResponsavel) {
        if (nome == null || nome.isEmpty()) {
            System.out.printf("Erro nome do produto inválido!%n");
            return;
        }
        if (descricao == null || descricao.isEmpty()) {
            System.out.printf("Erro descrição inválida%n");
            return;


        }
        if (preco <= 0) {
            System.out.printf("Erro preço inválido!%n");
        }
        if (estoque <= 0) {
            System.out.printf("Estoque inválido!%n");
            return;
        }


        Vendedor vendedorResp = VendedorService.buscarVendedorId(vendedorResponsavel);

        if (vendedorResp == null) {
            System.out.printf("Vendedor não cadastrado!%n");
            return;
        }

        Produto produto = new Produto(nome, descricao, preco, estoque, vendedorResp);
        System.out.printf("Registrando o produto para o vendedor%s%n", vendedorResp);
        produtos.add(produto);
    }

    public static void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.printf("Nenhum produto cadastrado%n");
            return;
        }

        for (Produto p : produtos) {
            System.out.printf("%s", p);
        }

    }


    public static Produto buscarProdutoID(int codigo) {
        if (produtos.isEmpty()) {
            System.out.printf("Nenhum produto!%n");
            return null;
        }
        for (Produto p : produtos) {
            if (codigo == p.getId()) {
                System.out.printf("Enviando produto para a main%n");
                return p;
            }
        }

        System.out.printf("Produto invalido!%n");
        return null;
    }

    public static void dadosProdutosMock() {
        cadastrarProduto("Mouse Gamer", "Mouse gamer Rappo V7", 187.00, 7, 1001);
        cadastrarProduto("Iphone X", "Iphone X lacrado", 1000, 2, 1002);
        cadastrarProduto("Guarda roupa", "Guarda roupa casal", 2300.00, 1, 1001);
        cadastrarProduto("Ps5", "ps5 2 controles", 4500, 11, 1003);
        cadastrarProduto("Esmalte", "Esmalte roxo", 5.59, 25, 1000);
        cadastrarProduto("Toalha de banho", "Toalha banho Dohler", 50.99, 9, 1002);
    }

}
