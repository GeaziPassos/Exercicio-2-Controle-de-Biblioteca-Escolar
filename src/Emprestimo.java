public class Emprestimo {
    Aluno aluno;
    Livro livro;
    boolean devolvido;

    public Emprestimo(Aluno aluno, Livro livro) {
        this.aluno = aluno;
        this.livro = livro;
        this.devolvido = false;
    }
}