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

/*Teste*/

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

    // ---------- Cadastros ----------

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

    // ---------- Consultas ----------

    public List<Item> getAcervo() { return new ArrayList<>(acervo); }
    public List<Usuario> getUsuarios() { return new ArrayList<>(usuarios); }
    public List<Emprestimo> getEmprestimos() { return new ArrayList<>(emprestimos); }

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

    /** Busca itens cujo título contém o texto informado (sem diferenciar maiúsculas). */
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
     * Busca itens por autor (ou editora, no caso de revistas) e ano.
     * Usa getResponsavel(), resolvido polimorficamente em cada subclasse.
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

    // ---------- Empréstimos ----------

    /** Empresta um item usando o prazo padrão do seu tipo. */
    public Emprestimo emprestar(int codigoItem, int idUsuario)
            throws ItemNaoEncontradoException, UsuarioNaoEncontradoException, ItemIndisponivelException {
        return emprestar(codigoItem, idUsuario, null);
    }

    /** Empresta um item com data de devolução prevista explícita (null = prazo padrão). */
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
    }//oi aaaaaaaa

    /** Registra a devolução do item informado. */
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
