package controle;

import excecoes.ItemIndisponivelException;
import excecoes.ItemNaoEncontradoException;
import excecoes.UsuarioNaoEncontradoException;
import modelo.Emprestimo;
import modelo.Item;
import modelo.Livro;
import modelo.Revista;
import modelo.Usuario;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe central: gerencia o acervo, os usuários e os empréstimos.
 * É serializável para que todo o estado possa ser salvo em disco.
 */
public class Biblioteca implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<Item> acervo = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private int proximoCodigoItem = 1;
    private int proximoIdUsuario = 1;

    // Cadastros 

    public Livro cadastrarLivro(String titulo, int ano, String autor, String isbn, int paginas) {
        Livro livro = new Livro(proximoCodigoItem, titulo, ano, autor, isbn, paginas);
        proximoCodigoItem++;
        acervo.add(livro);
        return livro;
    }

    public Revista cadastrarRevista(String titulo, int ano, int edicao, String periodicidade, String editora) {
        Revista revista = new Revista(proximoCodigoItem, titulo, ano, edicao, periodicidade, editora);
        proximoCodigoItem++;
        acervo.add(revista);
        return revista;
    }

    public Usuario cadastrarUsuario(String nome, String email) {
        Usuario usuario = new Usuario(proximoIdUsuario, nome, email);
        proximoIdUsuario++;
        usuarios.add(usuario);
        return usuario;
    }

    // Consultas, possui metodos getters para retornar o item, usuario e emprestimo.

    public List<Item> getAcervo() { 
        return new ArrayList<>(acervo); 
    }
    public List<Usuario> getUsuarios() { 
        return new ArrayList<>(usuarios); 
    }
    public List<Emprestimo> getEmprestimos() { 
        return new ArrayList<>(emprestimos); 
    }

    public Item buscarItemPorCodigo(int codigo) throws ItemNaoEncontradoException {
        for (Item item : acervo) {
            if (item.getCodigo() == codigo) {
                return item;
            }
        }
        throw new ItemNaoEncontradoException(codigo);
    }

    public Usuario buscarUsuarioPorId(int id) throws UsuarioNaoEncontradoException {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        throw new UsuarioNaoEncontradoException(id);
    }

    /** Busca itens com o titulo informado pelo usuário. */
    public List<Item> buscarItem(String titulo) {
        List<Item> resultado = new ArrayList<>();
        String termo = titulo.trim().toLowerCase();
        for (Item item : acervo) {
            if (item.getTitulo().toLowerCase().contains(termo)) {
                resultado.add(item);
            }
        }
        return resultado;
    }

    /**
     * Busca itens por autor ou editora, no caso de revistas, e ano.
     * Usa getResponsavel(), metodo resolvido em cada subclasse(polimorfismo).
     */
    public List<Item> buscarItem(String autor, int ano) {
        List<Item> resultado = new ArrayList<>();
        String termo = autor.trim().toLowerCase();
        for (Item item : acervo) {
            if (item.getAno() == ano && item.getResponsavel().toLowerCase().contains(termo)) {
                resultado.add(item);
            }
        }
        return resultado;
    }

    // ---------- Exclusões ----------

    /** Remove um item do acervo, se ele nao estiver disponivel a remocao nao acontece. */
    public boolean removerItem(int codigo) throws ItemNaoEncontradoException {
        Item item = buscarItemPorCodigo(codigo);
        if (!item.isDisponivel()) {
            return false;
        }
        acervo.remove(item);
        return true;
    }

    /** Remove um usuário, se ele tiver um empréstimo ativo a remocao nao é permitida.*/
    public boolean removerUsuario(int id) throws UsuarioNaoEncontradoException {
        Usuario usuario = buscarUsuarioPorId(id);
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.isAtivo() && emprestimo.getUsuario() == usuario) {
                return false;
            }
        }
        usuarios.remove(usuario);
        return true;
    }

    // Empréstimos 

    /** Empresta um item usando o prazo padrão do seu tipo. */
    public Emprestimo emprestar(int codigoItem, int idUsuario)
            throws ItemNaoEncontradoException, UsuarioNaoEncontradoException, ItemIndisponivelException {
        return emprestar(codigoItem, idUsuario, null);
    }

    /** Empresta um item, verifica se esse item existe e se o usuário existe, e se o item está disponível. */
    public Emprestimo emprestar(int codigoItem, int idUsuario, LocalDate dataPrevista)
            throws ItemNaoEncontradoException, UsuarioNaoEncontradoException, ItemIndisponivelException {
        Item item = buscarItemPorCodigo(codigoItem);
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        if (!item.isDisponivel()) {
            throw new ItemIndisponivelException(item.getTitulo());
        }
        Emprestimo emprestimo = (dataPrevista == null)
                ? new Emprestimo(item, usuario)
                : new Emprestimo(item, usuario, dataPrevista);
        item.setDisponivel(false);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    /** Realiza a devolucao do item e verifica se o mesmo esta emprestado. */
    public Emprestimo devolver(int codigoItem) throws ItemNaoEncontradoException {
        Item item = buscarItemPorCodigo(codigoItem);
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.isAtivo() && emprestimo.getItem() == item) {
                emprestimo.registrarDevolucao();
                return emprestimo;
            }
        }
        throw new ItemNaoEncontradoException("O item \"" + item.getTitulo() + "\" não possui empréstimo ativo.");
    }
}