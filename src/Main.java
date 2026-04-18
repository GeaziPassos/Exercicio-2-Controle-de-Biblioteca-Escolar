import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Emprestimo> emprestimos = new ArrayList<>();

        Livro livro1 = null;

        if (!"Java Básico".isEmpty() && 3 >= 0) {
            livro1 = new Livro("Java Básico", "Carlos", 3);
        }

        Aluno aluno1 = new Aluno("João");

        if (livro1.quantidade > 0) {
            Emprestimo e1 = new Emprestimo(aluno1, livro1);
            emprestimos.add(e1);
            livro1.quantidade--;
        }

        for (Emprestimo e : emprestimos) {
            if (!e.devolvido) {
                e.devolvido = true;
                e.livro.quantidade++;
                break;
            }
        }

        System.out.println("Livros emprestados:");
        for (Emprestimo e : emprestimos) {
            if (!e.devolvido) {
                System.out.println(e.livro.titulo);
            }
        }

        System.out.println("Alunos com livros em aberto:");
        for (Emprestimo e : emprestimos) {
            if (!e.devolvido) {
                System.out.println(e.aluno.nome);
            }
        }
    }
}