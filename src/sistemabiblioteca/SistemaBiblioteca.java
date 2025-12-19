public class SistemaBiblioteca {
    public static void main(String[] args) {
        // Protótipo de uma funcionalidade: Cadastrar e listar um livro, usuário e empréstimo
        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", "123456789");
        livro1.cadastrar();
        livro1.listar();

        Usuario usuario1 = new Usuario("João Silva", "12345678900", "999999999");
        usuario1.cadastrar();
        usuario1.listar();

        Emprestimo emprestimo1 = new Emprestimo(1, 1, new java.util.Date(), new java.util.Date());
        emprestimo1.registrar();
        emprestimo1.devolver();
    }
}
