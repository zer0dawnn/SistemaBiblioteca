import java.util.Date;  // Import necessário para usar Date

public class Emprestimo {
    private int idUsuario;
    private int idLivro;
    private Date dataEmprestimo;
    private Date dataDevolucao;

    // Construtor (para criar objetos Emprestimo)
    public Emprestimo(int idUsuario, int idLivro, Date dataEmprestimo, Date dataDevolucao) {
        this.idUsuario = idUsuario;
        this.idLivro = idLivro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    // Métodos (ações básicas)
    public void registrar() {
        System.out.println("Empréstimo registrado: Usuário ID " + idUsuario + ", Livro ID " + idLivro + ", Data: " + dataEmprestimo);
    }

    public void devolver() {
        System.out.println("Devolução registrada: Usuário ID " + idUsuario + ", Livro ID " + idLivro + ", Data de Devolução: " + dataDevolucao);
    }

    // Getters e Setters (para acessar atributos)
    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }

    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(Date dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public Date getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
}