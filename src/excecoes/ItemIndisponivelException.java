package excecoes;

/**
 * excecao lançada ao tentar emprestar um item que já está emprestado.
 */
public class ItemIndisponivelException extends Exception {
    private static final long serialVersionUID = 1L;

    public ItemIndisponivelException(String titulo) {
        super("O item \"" + titulo + "\" já está emprestado.");
    }
}
