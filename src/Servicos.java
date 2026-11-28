import java.util.Scanner;

public class Servicos {
    Scanner scanner = new Scanner(System.in);

    public Produto adicionarProdutos(int id){

        System.out.println("Digite o nome do produto: ");
        String nome = scanner.nextLine();
        System.out.println("Digite o valor do produto: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        Produto produto = new Produto(id, nome, valor);

        System.out.println("Produto adicionado com sucesso! ");

        return produto;
    }
}
