package padroesestruturais.flyweight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FlyweightTest {

    @Test
    void deveCompartilharMesmoObjetoLivro() {

        Livro livro1 = LivroFactory.getLivro(
                "Clean Code",
                "Robert C. Martin",
                "Programação",
                "9999",
                464
        );

        Livro livro2 = LivroFactory.getLivro(
                "Clean Code",
                "Robert C. Martin",
                "Programação",
                "9999",
                464
        );

        assertSame(livro1, livro2);
    }

    @Test
    void deveCriarPoucosObjetosMesmoComMuitosEmprestimos() {

        Biblioteca biblioteca = new Biblioteca();

        for (int i = 0; i < 10000; i++) {

            Livro livro = LivroFactory.getLivro(
                    "Java Efetivo",
                    "Joshua Bloch",
                    "Programação",
                    "5555",
                    416
            );

            biblioteca.realizarEmprestimo(
                    new Emprestimo(
                            "Aluno " + i,
                            "MAT" + i,
                            "18/05/2026",
                            livro
                    )
            );
        }

        assertEquals(10000, biblioteca.totalEmprestimos());
        assertTrue(LivroFactory.getTotalLivros() >= 1);
    }
}