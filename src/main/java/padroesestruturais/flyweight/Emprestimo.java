package padroesestruturais.flyweight;

public class Emprestimo {

    private final String aluno;
    private final String matricula;
    private final String dataEmprestimo;
    private final Livro livro;

    public Emprestimo(String aluno,
                      String matricula,
                      String dataEmprestimo,
                      Livro livro) {

        this.aluno = aluno;
        this.matricula = matricula;
        this.dataEmprestimo = dataEmprestimo;
        this.livro = livro;
    }

    public void exibirDetalhes() {
        System.out.println("\n===== EMPRÉSTIMO =====");
        System.out.println("Aluno: " + aluno);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Data: " + dataEmprestimo);
        System.out.println("Livro: " + livro.getTitulo());
        System.out.println("Autor: " + livro.getAutor());
        System.out.println("Categoria: " + livro.getCategoria());
    }
}