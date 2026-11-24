package modelo;

/**
 * Livro do acervo: acrescenta autor, ISBN e número de páginas.
 */
public class Livro extends Item {
    private static final long serialVersionUID = 1L;
    private static final int PRAZO_DIAS = 14;

    private String autor;
    private String isbn;
    private int paginas;

    public Livro(int codigo, String titulo, int ano, String autor, String isbn, int paginas) {
        super(codigo, titulo, ano);
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O autor não pode ser vazio.");
        }
        if (paginas <= 0) {
            throw new IllegalArgumentException("O número de páginas deve ser positivo.");
        }
        this.autor = autor.trim();
        this.isbn = isbn == null ? "" : isbn.trim();
        this.paginas = paginas;
    }

    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public int getPaginas() { return paginas; }

    @Override
    public String getTipo() { return "Livro"; }

    @Override
    public String getResponsavel() { return autor; }

    @Override
    public int getPrazoDevolucaoDias() { return PRAZO_DIAS; }

    @Override
    public String exibirDetalhes() {
        return "[Livro]\n" + detalhesComuns()
                + "\nAutor: " + autor
                + "\nISBN: " + isbn
                + "\nPáginas: " + paginas
                + "\nPrazo de devolução: " + PRAZO_DIAS + " dias";
    }
}
