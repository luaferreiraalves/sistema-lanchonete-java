import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        //Produto produto = new Produto(5525, "Café", 22.50);
        //System.out.println(produto.toString());
        Servicos servicos = new Servicos();
        Scanner scanner = new Scanner(System.in);
        ArrayList<Produto> produtos = new ArrayList<>();
        // Cria um objeto Scanner para capturar a entrada do usuário.
        boolean parar = false;
        int id = 1;

        do {
            int opcao = menu(scanner);

            switch (opcao) {

                case 2:
                    produtos.add(servicos.adicionarProdutos(id));
                    id++;
                    break;

                case 5:
                    parar = true;
                    System.out.println("Encerrando...");
                    break;
            }
        } while (!parar);
        
        //Chama o método menu() para exibir as opções do programa e capturar a escolha do usuário.
    }

    public static int menu(Scanner scanner) { // Método responsável por exibir o menu de opções e capturar a escolha do usuário.
        
        System.out.println("Digite a opção desejada: ");
        System.out.println("[1] Vender produto");
        System.out.println("[2] Adicionar produtos");
        System.out.println("[3] Listar produtos");
        System.out.println("[4] Deletar produto");
        System.out.println("[5] Sair (Encerrar programa)");

        int opcao = scanner.nextInt();

        return opcao;
    
    }
}
