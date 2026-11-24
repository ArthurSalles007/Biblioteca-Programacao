package modelo;

/**
 * Revista do acervo: acrescenta edição, periodicidade e editora.
 */
public class Revista extends Item {
    private static final long serialVersionUID = 1L;
    private static final int PRAZO_DIAS = 7;

    private int edicao;
    private String periodicidade;
    private String editora;

    public Revista(int codigo, String titulo, int ano, int edicao, String periodicidade, String editora) {
        super(codigo, titulo, ano);
        if (edicao <= 0) {
            throw new IllegalArgumentException("A edição deve ser positiva.");
        }
        if (editora == null || editora.trim().isEmpty()) {
            throw new IllegalArgumentException("A editora não pode ser vazia.");
        }
        this.edicao = edicao;
        this.periodicidade = periodicidade == null ? "" : periodicidade.trim();
        this.editora = editora.trim();
    }

    public int getEdicao() { return edicao; }
    public String getPeriodicidade() { return periodicidade; }
    public String getEditora() { return editora; }

    @Override
    public String getTipo() { return "Revista"; }

    @Override
    public String getResponsavel() { return editora; }

    @Override
    public int getPrazoDevolucaoDias() { return PRAZO_DIAS; }

    @Override
    public String exibirDetalhes() {
        return "[Revista]\n" + detalhesComuns()
                + "\nEdição: " + edicao
                + "\nPeriodicidade: " + periodicidade
                + "\nEditora: " + editora
                + "\nPrazo de devolução: " + PRAZO_DIAS + " dias";
    }
}
