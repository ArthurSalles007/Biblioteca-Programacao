package modelo;

/**
 * Revista do acervo possui acrescenta edição, periodicidade e editora. Herda Item e implementa os métodos abstratos.
 */
public class Revista extends Item {
    private static final long serialVersionUID = 1L;
    private static final int PRAZO_DIAS = 7;//prazo eh diferente do livro, definido como constante na classe Revista.

    private int edicao;
    private String periodicidade;
    private String editora;

    //Construtor da revista, recebe os atributos da revista e chama o construtor da classe mãe Item.
    public Revista(int codigo, String titulo, int ano, int edicao, String periodicidade, String editora) {
        super(codigo, titulo, ano);
        if (edicao <= 0) {
            throw new IllegalArgumentException("A edição deve ser positiva.");
        }
        if (editora == null || editora.trim().isEmpty()) {
            throw new IllegalArgumentException("A editora não pode ser vazia.");
        }
        this.edicao = edicao;
        this.periodicidade = periodicidade == null ? "" : periodicidade.trim();//Se a periodicidade nao for informada, atribui uma string vazia. Para nao dar problema no trim().
        this.editora = editora.trim();
    }

    public int getEdicao() { 
        return edicao; 
    }
    public String getPeriodicidade() { 
        return periodicidade; 
    }
    public String getEditora() { 
        return editora; 
    }

    //Sobreescrita dos métodos abstratos da classe mãe Item, para retornar o tipo, responsável e prazo de devolução da revista.
    @Override
    public String getTipo() { 
        return "Revista"; 
    }

    @Override
    public String getResponsavel() { 
        return editora; 
    }

    @Override
    public int getPrazoDevolucaoDias() { 
        return PRAZO_DIAS; 
    }
    

    @Override
    public String exibirDetalhes() {
        return "[Revista]\n" + detalhesComuns()
                + "\nEdição: " + edicao
                + "\nPeriodicidade: " + periodicidade
                + "\nEditora: " + editora
                + "\nPrazo de devolução: " + PRAZO_DIAS + " dias";
    }
}
