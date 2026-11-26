package excecoes;

/**
 * excecao lançada quando um item do acervo ou um empréstimo ativo do item
 * não é encontrado.
 */
public class ItemNaoEncontradoException extends Exception {
    private static final long serialVersionUID = 1L;

    public ItemNaoEncontradoException(String mensagem) {
        super(mensagem);
    }

    public ItemNaoEncontradoException(int codigo) {
        super("Item com código " + codigo + " não encontrado.");
    }
}
