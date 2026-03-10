public class Livro {

    String titulo;      // Guarda o título do livro
    String autor;       // Guarda o autor do livro
    boolean emprestado; // Indica se o livro está emprestado ou não

    // Construtor da classe Livro
    public Livro(String titulo, String autor) {
        this.titulo = titulo;   // Recebe o título digitado
        this.autor = autor;     // Recebe o autor digitado
        this.emprestado = false; // Todo livro começa disponível
    }

    // Método para mostrar as informações do livro
    public void mostrar() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Emprestado: " + emprestado);
    }
}