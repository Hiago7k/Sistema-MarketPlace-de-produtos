package MarketPlaceProdutos;

import java.util.Scanner;

public class Starter {
    private final Scanner teclado = new Scanner(System.in);
    private int opcao = -1;


    public void initializer() {
        do {
            System.out.printf("%n");
            System.out.printf(":::::::::::::::::::::::::::::::::::%n");
            System.out.printf("------ PineApple MarketPlace ------%n");
            System.out.printf(":::::::::::::::::::::::::::::::::::%n");
            System.out.printf("1 - Cadastrar vendedores%n");
            System.out.printf("2 - Cadastrar clientes%n");
            System.out.printf("3 - Cadastrar produtos%n");
            System.out.printf("4 - Fazer um pedido%n");
            System.out.printf("4 - Listar meus Pedidos%n");
            System.out.printf("Digite uma opção!%n");
            opcao = teclado.nextInt();



        }while (opcao != 0);


    }

}
