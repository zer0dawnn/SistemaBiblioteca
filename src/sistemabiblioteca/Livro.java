public class Livro {
    private String titulo;
    private String autor;
    private String isbn;

    // Construtor (para criar objetos Livro)
    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    // Métodos (ações básicas)
    public void cadastrar() {
        System.out.println("Livro cadastrado: " + titulo);
    }

    public void listar() {
        System.out.println("Título: " + titulo + ", Autor: " + autor + ", ISBN: " + isbn);
    }

    // Getters e Setters (para acessar atributos)
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}