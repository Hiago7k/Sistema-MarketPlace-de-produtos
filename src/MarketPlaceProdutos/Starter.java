package MarketPlaceProdutos;

import java.util.Scanner;

public class Starter {
    private final Scanner teclado = new Scanner(System.in);
    private int opcao = -1;

    public void initializer() {
        do {
            exibeMenu();
            switch (opcao){
                case 1:
                    // cadastrar vendedor
                    break;
                case 2:
                    // cadastrar cliente
                    break;
                case 3:
                    // cadastrar produto
                    break;
                case 4:
                    //fazer um pedido
                    break;
                case 5:
                    // listar Pedido
                    break;
                case 6:
                    //alterar cliente em atendimento
                    break;
                case 0:
                    System.out.printf("Até logo%n");
                    break;
                default:
                    System.out.printf("Opção invalida!%n");
                    break;
            }
        }while (opcao != 0);
    }


    public void exibeMenu(){
        System.out.printf("%n");
        System.out.printf(":::::::::::::::::::::::::::::::::::%n");
        System.out.printf("------ PineApple MarketPlace ------%n");
        System.out.printf(":::::::::::::::::::::::::::::::::::%n");
        System.out.printf("1 - Cadastrar vendedores%n");
        System.out.printf("2 - Cadastrar clientes%n");
        System.out.printf("3 - Cadastrar produtos%n");
        System.out.printf("4 - Fazer um pedido%n");
        System.out.printf("5 - Listar meus Pedidos%n");
        System.out.printf("6 - Alterar cliente atendimento%n");
        System.out.printf("0 - Fechar sistema%n");
        System.out.printf("Digite uma opção!%n");
        opcao = teclado.nextInt();
    }

}
