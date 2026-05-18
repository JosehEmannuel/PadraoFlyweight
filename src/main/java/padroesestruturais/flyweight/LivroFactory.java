package padroesestruturais.flyweight;

import java.util.HashMap;
import java.util.Map;

public class LivroFactory {

    private static final Map<String, Livro> livros = new HashMap<>();

    public static Livro getLivro(String titulo,
                                 String autor,
                                 String categoria,
                                 String isbn,
                                 int paginas) {

        Livro livro = livros.get(isbn);

        if (livro == null) {
            livro = new Livro(titulo, autor, categoria, isbn, paginas);
            livros.put(isbn, livro);
        }

        return livro;
    }

    public static int getTotalLivros() {
        return livros.size();
    }
}