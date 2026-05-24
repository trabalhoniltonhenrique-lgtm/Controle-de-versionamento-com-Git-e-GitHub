import java.util.ArrayList;
import java.util.Scanner;

public class ListaDeNomes {

    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Adicionar nome");
            System.out.println("2 - Remover nome");
            System.out.println("3 - Listar nomes");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome a adicionar: ");
                    String nomeAdicionar = scanner.nextLine();
                    nomes.add(nomeAdicionar);
                    System.out.println("Nome adicionado com sucesso!");
                    break;

                case 2:
                    System.out.print("Digite o nome a remover: ");
                    String nomeRemover = scanner.nextLine();
                    if (nomes.remove(nomeRemover)) {
                        System.out.println("Nome removido com sucesso!");
                    } else {
                        System.out.println("Nome não encontrado!");
                    }
                    break;

                case 3:
                    System.out.println("\nLista de nomes:");
                    if (nomes.isEmpty()) {
                        System.out.println("Nenhum nome cadastrado.");
                    } else {
                        for (String nome : nomes) {
                            System.out.println("- " + nome);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}