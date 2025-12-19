public class Usuario {
    private String nome;
    private String cpf;
    private String telefone;

    // Construtor (para criar objetos Usuario)
    public Usuario(String nome, String cpf, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    // Métodos (ações básicas)
    public void cadastrar() {
        System.out.println("Usuário cadastrado: " + nome);
    }

    public void listar() {
        System.out.println("Nome: " + nome + ", CPF: " + cpf + ", Telefone: " + telefone);
    }

    // Getters e Setters (para acessar atributos)
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}