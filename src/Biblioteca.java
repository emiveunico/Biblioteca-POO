import java.util.ArrayList;

public class Biblioteca {

    ArrayList<Livro> livros = new ArrayList<>();
    ArrayList<Usuario> usuarios = new ArrayList<>();

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void listarLivros() {
        for (int i = 0; i < livros.size(); i++) {
            System.out.println(i + " - " + livros.get(i).titulo);
        }
    }

    public void emprestarLivro(int indice) {
        Livro livro = livros.get(indice);

        if (!livro.emprestado) {
            livro.emprestado = true;
            System.out.println("Livro emprestado com sucesso!");
        } else {
            System.out.println("Livro já está emprestado.");
        }
    }
}