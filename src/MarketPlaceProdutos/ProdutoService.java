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

        if (vendedorResp == null){
            System.out.printf("Vendedor não cadastrado!%n");
            return;
        }

        Produto produto = new Produto(nome, descricao, preco, estoque, vendedorResp);
        System.out.printf("Registrando o produto para o vendedor%s%n", vendedorResp);
        produtos.add(produto);
    }

    public static void listarProdutos(){
        if (produtos.isEmpty()){
            System.out.printf("Nenhum produto cadastrado%n");
            return;
        }

        for (Produto p : produtos){
            System.out.printf("%s", p);
        }

    }

}
