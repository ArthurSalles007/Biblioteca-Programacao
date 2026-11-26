package excecoes;

/**
 * excecao lançada quando um usuário informado não existe no cadastro.
 */
public class UsuarioNaoEncontradoException extends Exception {
    private static final long serialVersionUID = 1L;

    public UsuarioNaoEncontradoException(int id) {
        super("Usuário com ID " + id + " não encontrado.");
    }
}
