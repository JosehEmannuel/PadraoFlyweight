package padroesestruturais.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private final List<Emprestimo> emprestimos = new ArrayList<>();

    public void realizarEmprestimo(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    public void listarEmprestimos() {
        for (Emprestimo emprestimo : emprestimos) {
            emprestimo.exibirDetalhes();
        }
    }

    public int totalEmprestimos() {
        return emprestimos.size();
    }
}