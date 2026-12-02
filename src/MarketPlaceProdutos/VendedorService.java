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

    public static Vendedor buscarVendedorId(int id){
        if (vendedores.isEmpty()){
            System.out.printf("Nenhum vendedor registrado%n");
            return null;
        }

        for (Vendedor v : vendedores){
            if (id == v.getId()){
                System.out.printf("Vendedor encontrado%n");
                return v;
            }
        }

        return null;
    }

    public static void dadosMockVendedor(){
        vendedores.add(new Vendedor("Amazon", "83.213.235.122-77"));
        vendedores.add(new Vendedor("Josiel Ferreira", "23.132.232.742-23"));
        vendedores.add(new Vendedor("Fagar Shop", "11.232.534.133-75"));
        vendedores.add(new Vendedor("Josi Butique", "674.985.434.136-645"));
    }

}
