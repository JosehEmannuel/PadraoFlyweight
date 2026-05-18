package padroesestruturais.flyweight;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        Livro livro1 = LivroFactory.getLivro(
                "Clean Code",
                "Robert C. Martin",
                "Programação",
                "1111",
                464
        );

        Livro livro2 = LivroFactory.getLivro(
                "Design Patterns",
                "GoF",
                "Engenharia de Software",
                "2222",
                395
        );

        Livro livro3 = LivroFactory.getLivro(
                "Clean Code",
                "Robert C. Martin",
                "Programação",
                "1111",
                464
        );

        biblioteca.realizarEmprestimo(
                new Emprestimo(
                        "João Silva",
                        "2025001",
                        "15/05/2026",
                        livro1
                )
        );

        biblioteca.realizarEmprestimo(
                new Emprestimo(
                        "Maria Souza",
                        "2025002",
                        "16/05/2026",
                        livro2
                )
        );

        biblioteca.realizarEmprestimo(
                new Emprestimo(
                        "Pedro Lima",
                        "2025003",
                        "17/05/2026",
                        livro3
                )
        );

        biblioteca.listarEmprestimos();

        System.out.println("\n===== RESULTADO FLYWEIGHT =====");
        System.out.println("Total de empréstimos: " + biblioteca.totalEmprestimos());
        System.out.println("Total de objetos Livro compartilhados: " +
                LivroFactory.getTotalLivros());
    }
}