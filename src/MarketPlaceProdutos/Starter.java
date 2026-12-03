package MarketPlaceProdutos;

import java.util.Scanner;

public class Starter {
    private final Scanner teclado = new Scanner(System.in);
    private int opcao = -1;

    // private Cliente cliente = new Cliente("Visitante", "000.000.000-00", 0.00);
    // private Cliente clienteAtendimento = cliente;


    private Cliente clienteAtendimento = new Cliente("Visitante", "000.000.000-00", 0.00);

    private Produto produtoEscolhido = new Produto(null, null, 0, 0, null);

    public void initializer() {
        ClienteService.dadosMockCliente();
        VendedorService.dadosMockVendedor();
        ProdutoService.dadosProdutosMock();


        do {
            exibeMenu();
            switch (opcao) {
                case 1:
                    cadastrarVendedor();  // cadastrar vendedor
                    break;
                case 2:
                    cadastrarCliente(); // cadastrar cliente
                    break;
                case 3:
                    cadastrarProduto();  // cadastrar produto
                    break;
                case 4:
                    //fazer um pedido / editar pedido
                    System.out.printf("Digite o código do produto que deseja%n");
                    int codigoProduto = teclado.nextInt();

                    produtoEscolhido =  ProdutoService.buscarProdutoID(codigoProduto);

                    if (produtoEscolhido == null){
                        System.out.printf("Código de produto não encontrado!%n");
                        continue; // return dps
                    }


                    PedidoService.salvarPedido(produtoEscolhido, clienteAtendimento);

                    break;
                case 5:
                    // listar Pedido

                    System.out.printf("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::%n");
                    System.out.printf("--------------- Exibindo seus Pedidos ---------------%n");
                    PedidoService.listarPedidoDoCliente(clienteAtendimento);
                    System.out.printf("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::%n");

                    break;
                case 6:
                    // listar clientes
                    exibirClientes();
                    break;
                case 7:
                    // listar vendedores
                    listarVendedores();
                    break;
                case 8:
                    // listar produtos
                    listarProduto();
                    break;
                case 9:
                    //alterar cliente em atendimento
                    trocarCliente();
                    break;
                case 0:
                    System.out.printf("Até logo%n");
                    break;
                default:
                    System.out.printf("Opção invalida!%n");
                    break;
            }
        } while (opcao != 0);
    }


    public void exibeMenu() {
        System.out.printf("----------------------------------------------------------------------%n");
        System.out.printf("%n");
        System.out.printf("Em atendimento com -> %s%n", clienteAtendimento.toString());
        System.out.printf(":::::::::::::::::::::::::::::::::::%n");
        System.out.printf("------ PineApple MarketPlace ------%n");
        System.out.printf(":::::::::::::::::::::::::::::::::::%n");
       // System.out.printf("1 - Cadastrar vendedores%n");
       // System.out.printf("2 - Cadastrar clientes%n");
      //  System.out.printf("3 - Cadastrar produtos%n");
        System.out.printf("4 - Fazer um pedido%n");
        System.out.printf("5 - Listar meus Pedidos%n");
        System.out.printf("6 - Listar Clientes%n");
        System.out.printf("7 - Listar Vendedores%n");
        System.out.printf("8 - Listar Produtos%n");
        System.out.printf("9 - Alterar cliente atendimento%n");
        System.out.printf("0 - Fechar sistema%n");
        System.out.printf("Digite uma opção!%n");
        opcao = teclado.nextInt();
        teclado.nextLine();
    }

    public void cadastrarCliente() {
        System.out.printf("Informe o nome do cliente!%n");
        String nome = teclado.nextLine();

        System.out.printf("Informe o CPF%n");
        String CPF = teclado.nextLine();

        System.out.printf("Informe o saldo%n");
        double saldo = teclado.nextDouble();
        teclado.nextLine();

        ClienteService.cadastroCliente(nome, CPF, saldo);

    }

    public void exibirClientes() {
        System.out.printf("Exibindo clientes Cadastrados no sistema%n");
        ClienteService.listarClientes();
    }

    public void trocarCliente() {
        System.out.printf("Digite o código do cliente que deseja trocar%n");
        int codigoCliente = teclado.nextInt();

        if (ClienteService.buscarClienteId(codigoCliente) != null) {
            clienteAtendimento = ClienteService.buscarClienteId(codigoCliente);
            System.out.printf("Trocando para o cliente %s%n", clienteAtendimento);
        }else {
            System.out.printf("Cliente não cadastrado no sistema%n");
            return;
        }

    }

    public void cadastrarVendedor() {
        System.out.printf("Digite o nome do vendedor%n");
        String nome = teclado.nextLine();

        System.out.printf("Digite o CNPJ%n");
        String CNPJ = teclado.nextLine();

        VendedorService.cadastrarVendedor(nome, CNPJ);
    }

    public void listarVendedores() {
        System.out.printf("Listando vendedores%n");
        VendedorService.listarVendedores();
    }

    public void cadastrarProduto() {
        System.out.printf("Digite o nome do produto!%n");
        String nomeProduto = teclado.nextLine();

        System.out.printf("Digite a descrição do produto!%n");
        String descProduto = teclado.nextLine();

        System.out.printf("Digite o preço do produto R$%n");
        double precoProduto = teclado.nextDouble();

        System.out.printf("Digite o estoque do produto!%n");
        int estoqueProduto = teclado.nextInt();

        System.out.printf("Digite o ID do vendedor responsável%n");
        int vendedorResponsavel = teclado.nextInt();
        ProdutoService.cadastrarProduto(nomeProduto, descProduto, precoProduto, estoqueProduto, vendedorResponsavel);
    }

    public void listarProduto() {
        System.out.printf("----- Listando Produtos -----%n");
        ProdutoService.listarProdutos();
    }

}
