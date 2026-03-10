import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcao;

        do {

            System.out.println("\n=== SISTEMA BIBLIOTECA ===");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Cadastrar Usuário");
            System.out.println("3 - Listar Livros");
            System.out.println("4 - Emprestar Livro");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Título do livro: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Autor do livro: ");
                    String autor = scanner.nextLine();

                    biblioteca.adicionarLivro(new Livro(titulo, autor));
                    break;

                case 2:
                    System.out.print("Nome do usuário: ");
                    String nome = scanner.nextLine();

                    biblioteca.adicionarUsuario(new Usuario(nome));

                    break;

                case 3:
                    biblioteca.listarLivros();
                    break;

                case 4:
                    biblioteca.listarLivros();

                    System.out.print("Digite o índice do livro: ");
                    int indice = scanner.nextInt();

                    biblioteca.emprestarLivro(indice);
                    break;

            }

        } while (opcao != 0);

        scanner.close();
    }
}