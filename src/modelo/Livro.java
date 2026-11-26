package modelo;

/**
 * Livro do acervo: possui autor, ISBN e número de páginas. Herda Item e implementa os métodos abstratos.
 */
public class Livro extends Item {
    private static final long serialVersionUID = 1L;
    private static final int PRAZO_DIAS = 14;

    private String autor;
    private String isbn;
    private int paginas;

    //Construtor do livro, recebe os atributos do livro e chama o construtor da classe mãe Item.
    public Livro(int codigo, String titulo, int ano, String autor, String isbn, int paginas) {
        super(codigo, titulo, ano);
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O autor não pode ser vazio.");
        }
        if (paginas <= 0) {
            throw new IllegalArgumentException("O número de páginas deve ser positivo."); // tratamento das exceções de autor e páginas.
        }
        this.autor = autor.trim();
        this.isbn = isbn == null ? "" : isbn.trim();
        this.paginas = paginas;
    }

    public String getAutor() { 
        return autor; 
    }
    public String getIsbn() { 
        return isbn; 
    }
    public int getPaginas() { 
        return paginas; 
    }

    //Sobreescrita dos métodos abstratos da classe mãe Item, para retornar o tipo, responsável e prazo de devolução do livro.
    @Override
    public String getTipo() { 
        return "Livro"; 
    }

    @Override
    public String getResponsavel() { 
        return autor; 
    }

    @Override
    public int getPrazoDevolucaoDias() { 
        return PRAZO_DIAS; //prazo de devolução de 14 dias para livros. Constante definida na classe Livro.
    }

    @Override
    public String exibirDetalhes() {
        return "[Livro]\n" + detalhesComuns()
                + "\nAutor: " + autor
                + "\nISBN: " + isbn
                + "\nPáginas: " + paginas
                + "\nPrazo de devolução: " + PRAZO_DIAS + " dias";
    }
}
