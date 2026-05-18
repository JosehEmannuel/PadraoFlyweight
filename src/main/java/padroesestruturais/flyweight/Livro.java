package padroesestruturais.flyweight;

public class Livro {

    private final String titulo;
    private final String autor;
    private final String categoria;
    private final String isbn;
    private final int paginas;

    public Livro(String titulo, String autor, String categoria, String isbn, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.isbn = isbn;
        this.paginas = paginas;

        System.out.println("Livro criado: " + titulo);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPaginas() {
        return paginas;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", categoria='" + categoria + '\'' +
                ", isbn='" + isbn + '\'' +
                ", paginas=" + paginas +
                '}';
    }
}