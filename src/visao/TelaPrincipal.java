package visao;

import controle.Biblioteca;
import excecoes.ItemIndisponivelException;
import excecoes.ItemNaoEncontradoException;
import excecoes.UsuarioNaoEncontradoException;
import modelo.Emprestimo;
import modelo.Item;
import modelo.Usuario;
import persistencia.GerenciadorArquivos;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/**
 * Janela principal: abas de acervo, cadastro de itens, usuários e empréstimos.
 * Aciona as operações da Biblioteca e exibe os erros em caixas de diálogo.
 * Trata os cliques dos botões em actionPerformed e o fechamento da janela em windowClosing.
 */
public class TelaPrincipal extends JFrame implements ActionListener, WindowListener {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Atributos da classe
    private Biblioteca biblioteca;
    private GerenciadorArquivos gerenciador;

    // Tabelas e seus modelos
    private ModeloTabela modeloAcervo;
    private ModeloTabela modeloUsuarios;
    private ModeloTabela modeloEmprestimos;
    private JTable tabelaAcervo;
    private JTable tabelaUsuarios;
    private JTable tabelaEmprestimos;

    // Menu
    private JMenuItem itemSalvar;
    private JMenuItem itemSair;

    // Aba do acervo
    private JTextField campoBuscaTitulo;
    private JTextField campoBuscaAutor;
    private JTextField campoBuscaAno;
    private JButton botaoBuscarTitulo;
    private JButton botaoBuscarAutor;
    private JButton botaoMostrarTodos;
    private JComboBox<Usuario> comboUsuarios;
    private JButton botaoEmprestar;
    private JButton botaoDevolver;
    private JButton botaoDetalhes;
    private JButton botaoExcluirItem;

    // Aba de cadastro de item
    private JComboBox<String> comboTipo;
    private JTextField campoTitulo;
    private JTextField campoAno;
    private JTextField campoAutor;
    private JTextField campoIsbn;
    private JTextField campoPaginas;
    private JTextField campoEdicao;
    private JTextField campoPeriodicidade;
    private JTextField campoEditora;
    private CardLayout cartoes;
    private JPanel painelEspecifico;
    private JButton botaoCadastrarItem;

    // Aba de usuários
    private JTextField campoNomeUsuario;
    private JTextField campoEmailUsuario;
    private JButton botaoCadastrarUsuario;
    private JButton botaoExcluirUsuario;

    //Construtor da tela principal, 
    //recebe a biblioteca e o gerenciador de arquivos, configura a janela, cria o menu e as abas, e atualiza os dados exibidos.
    public TelaPrincipal(Biblioteca biblioteca, GerenciadorArquivos gerenciador) {
        super("Sistema de Gerenciamento de Biblioteca");
        this.biblioteca = biblioteca;
        this.gerenciador = gerenciador;

        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);//Garante que o usuário não feche a janela sem salvar os dados, chamando o método sair() no evento windowClosing, para que o salvamento seja tentado antes de fechar a aplicação.
        addWindowListener(this);

        criarMenu();

        JTabbedPane abas = new JTabbedPane(); 
        abas.addTab("Acervo", criarPainelAcervo()); 
        abas.addTab("Cadastrar item", criarPainelCadastroItem());
        abas.addTab("Usuários", criarPainelUsuarios());
        abas.addTab("Empréstimos", criarPainelEmprestimos());
        add(abas); //Cria as abas da janela, cada uma com seu painel correspondente, e adiciona o JTabbedPane à janela principal.

        atualizarTudo();// Atualiza os dados exibidos nas tabelas e nos campos da interface, garantindo que a tela inicial mostre as informações mais recentes da biblioteca.
    }

    // Construção da interface 

    private void criarMenu() {
        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Arquivo"); //Cria o menu "Arquivo" com as opções "Salvar" e "Sair", e adiciona os listeners para tratar os eventos de clique.
        itemSalvar = new JMenuItem("Salvar");
        itemSair = new JMenuItem("Sair");
        itemSalvar.addActionListener(this);
        itemSair.addActionListener(this);
        menu.add(itemSalvar);
        menu.add(itemSair);
        barra.add(menu);
        setJMenuBar(barra);
    }

    private JPanel criarPainelAcervo() {
        JPanel painel = new JPanel(new BorderLayout(5, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        // Adiciona uma borda vazia ao redor do painel, com 8 pixels de espaço em cada lado, para melhorar a aparência e evitar que os componentes fiquem colados nas bordas da janela.

        // Busca (parte de cima)
        campoBuscaTitulo = new JTextField(14);
        campoBuscaAutor = new JTextField(10);
        campoBuscaAno = new JTextField(5);
        botaoBuscarTitulo = new JButton("Buscar");
        botaoBuscarAutor = new JButton("Buscar");
        botaoMostrarTodos = new JButton("Mostrar todos");
        botaoBuscarTitulo.addActionListener(this);
        botaoBuscarAutor.addActionListener(this);
        botaoMostrarTodos.addActionListener(this);

        JPanel busca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        busca.add(new JLabel("Título:"));
        busca.add(campoBuscaTitulo);
        busca.add(botaoBuscarTitulo);
        busca.add(new JLabel("   Autor/Editora:"));
        busca.add(campoBuscaAutor);
        busca.add(new JLabel("Ano:"));
        busca.add(campoBuscaAno);
        busca.add(botaoBuscarAutor);
        busca.add(botaoMostrarTodos);
        painel.add(busca, BorderLayout.NORTH);

        // Tabela (centro)
        String[] colunas = {"Código", "Tipo", "Título", "Ano", "Autor/Editora", "Situação"};
        modeloAcervo = new ModeloTabela(colunas);
        tabelaAcervo = new JTable(modeloAcervo);
        tabelaAcervo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); //Permite que o usuário selecione apenas uma linha da tabela por vez, evitando confusão ao realizar ações como empréstimo ou exclusão de itens.
        painel.add(new JScrollPane(tabelaAcervo), BorderLayout.CENTER);

        // Ações (parte de baixo)
        comboUsuarios = new JComboBox<Usuario>();
        botaoEmprestar = new JButton("Emprestar");
        botaoDevolver = new JButton("Devolver");
        botaoDetalhes = new JButton("Ver detalhes");
        botaoExcluirItem = new JButton("Excluir item");
        botaoEmprestar.addActionListener(this);
        botaoDevolver.addActionListener(this);
        botaoDetalhes.addActionListener(this);
        botaoExcluirItem.addActionListener(this);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.LEFT)); //Adiciona os botões e o combo de usuários na parte inferior do painel, permitindo que o usuário realize ações como emprestar, devolver, ver detalhes ou excluir itens selecionados na tabela.
        acoes.add(new JLabel("Usuário:"));
        acoes.add(comboUsuarios);
        acoes.add(botaoEmprestar);
        acoes.add(botaoDevolver);
        acoes.add(botaoDetalhes);
        acoes.add(botaoExcluirItem);
        painel.add(acoes, BorderLayout.SOUTH);
        return painel;
    }

    private JPanel criarPainelCadastroItem() {
        JPanel externo = new JPanel(new BorderLayout());
        externo.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));

        comboTipo = new JComboBox<String>(new String[]{"Livro", "Revista"});
        comboTipo.addActionListener(this);
        campoTitulo = new JTextField();
        campoAno = new JTextField();

        JPanel comum = new JPanel(new GridLayout(0, 2, 8, 8));
        comum.add(new JLabel("Tipo:"));
        comum.add(comboTipo);
        comum.add(new JLabel("Título:"));
        comum.add(campoTitulo);
        comum.add(new JLabel("Ano:"));
        comum.add(campoAno);

        // Campos específicos de livro
        campoAutor = new JTextField();
        campoIsbn = new JTextField();
        campoPaginas = new JTextField();
        JPanel livro = new JPanel(new GridLayout(0, 2, 8, 8));
        livro.add(new JLabel("Autor:"));
        livro.add(campoAutor);
        livro.add(new JLabel("ISBN:"));
        livro.add(campoIsbn);
        livro.add(new JLabel("Páginas:"));
        livro.add(campoPaginas);

        // Campos específicos de revista
        campoEdicao = new JTextField();
        campoPeriodicidade = new JTextField();
        campoEditora = new JTextField();
        JPanel revista = new JPanel(new GridLayout(0, 2, 8, 8));
        revista.add(new JLabel("Edição:"));
        revista.add(campoEdicao);
        revista.add(new JLabel("Periodicidade:"));
        revista.add(campoPeriodicidade);
        revista.add(new JLabel("Editora:"));
        revista.add(campoEditora);

        // O CardLayout mostra só um dos dois painéis, conforme o tipo escolhido
        cartoes = new CardLayout();
        painelEspecifico = new JPanel(cartoes);
        painelEspecifico.add(livro, "Livro");
        painelEspecifico.add(revista, "Revista");

        botaoCadastrarItem = new JButton("Cadastrar item");
        botaoCadastrarItem.addActionListener(this);
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rodape.add(botaoCadastrarItem);

        JPanel centro = new JPanel(new BorderLayout(0, 8));
        centro.add(comum, BorderLayout.NORTH);
        centro.add(painelEspecifico, BorderLayout.CENTER);
        externo.add(centro, BorderLayout.CENTER);
        externo.add(rodape, BorderLayout.SOUTH);
        return externo;
    }

    private JPanel criarPainelUsuarios() {
        JPanel painel = new JPanel(new BorderLayout(5, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        campoNomeUsuario = new JTextField(18);
        campoEmailUsuario = new JTextField(18);
        botaoCadastrarUsuario = new JButton("Cadastrar usuário");
        botaoCadastrarUsuario.addActionListener(this);

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
        form.add(new JLabel("Nome:"));
        form.add(campoNomeUsuario);
        form.add(new JLabel("E-mail:"));
        form.add(campoEmailUsuario);
        form.add(botaoCadastrarUsuario);
        painel.add(form, BorderLayout.NORTH);

        String[] colunas = {"ID", "Nome", "E-mail"};
        modeloUsuarios = new ModeloTabela(colunas);
        tabelaUsuarios = new JTable(modeloUsuarios);
        tabelaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        painel.add(new JScrollPane(tabelaUsuarios), BorderLayout.CENTER);//O JScrollPane permite que a tabela seja rolada caso o número de usuários cadastrados exceda o espaço disponível na tela.

        botaoExcluirUsuario = new JButton("Excluir usuário"); //Adiciona o botão de exclusão de usuário, que permite ao usuário da aplicação remover um usuário selecionado na tabela, chamando o método excluirUsuario() quando clicado.
        botaoExcluirUsuario.addActionListener(this);
        JPanel rodape = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rodape.add(botaoExcluirUsuario);
        painel.add(rodape, BorderLayout.SOUTH);
        return painel;
    }

    private JPanel criarPainelEmprestimos() {
        JPanel painel = new JPanel(new BorderLayout());
        String[] colunas = {"Item", "Usuário", "Empréstimo", "Prev. devolução", "Devolução", "Status"};
        modeloEmprestimos = new ModeloTabela(colunas);
        tabelaEmprestimos = new JTable(modeloEmprestimos);
        painel.add(new JScrollPane(tabelaEmprestimos), BorderLayout.CENTER);
        return painel;
    }

    // Eventos de botões e menus 

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origem = e.getSource();

        if (origem == botaoBuscarTitulo) {
            buscarPorTitulo();
        } else if (origem == botaoBuscarAutor) {
            buscarPorAutorAno();
        } else if (origem == botaoMostrarTodos) {
            preencherAcervo(biblioteca.getAcervo());
        } else if (origem == botaoEmprestar) {
            emprestar();
        } else if (origem == botaoDevolver) {
            devolver();
        } else if (origem == botaoDetalhes) {
            mostrarDetalhes();
        } else if (origem == comboTipo) {
            cartoes.show(painelEspecifico, (String) comboTipo.getSelectedItem());
        } else if (origem == botaoCadastrarItem) {
            cadastrarItem();
        } else if (origem == botaoCadastrarUsuario) {
            cadastrarUsuario();
        } else if (origem == botaoExcluirItem) {
            excluirItem();
        } else if (origem == botaoExcluirUsuario) {
            excluirUsuario();
        } else if (origem == itemSalvar) {
            salvar(true);
        } else if (origem == itemSair) {
            sair();
        }
    }

    // Eventos da janela 

    @Override
    public void windowClosing(WindowEvent e) {
        sair();
    }

    @Override
    public void windowOpened(WindowEvent e) { }

    @Override
    public void windowClosed(WindowEvent e) { }

    @Override
    public void windowIconified(WindowEvent e) { }

    @Override
    public void windowDeiconified(WindowEvent e) { }

    @Override
    public void windowActivated(WindowEvent e) { }

    @Override
    public void windowDeactivated(WindowEvent e) { } 
    /* Todos os métodos acima são implementações vazias da interface WindowListener, 
    que são necessárias para tratar eventos de janela, mas não são utilizados neste caso específico. */

    // Atualização das tabelas

    private void atualizarTudo() { // Atualiza todas as tabelas e campos da interface, garantindo que os dados exibidos estejam sempre atualizados com o estado atual da biblioteca.
        preencherAcervo(biblioteca.getAcervo());

        modeloUsuarios.setRowCount(0);
        comboUsuarios.removeAllItems();
        for (Usuario u : biblioteca.getUsuarios()) {
            modeloUsuarios.addRow(new Object[]{u.getId(), u.getNome(), u.getEmail()});
            comboUsuarios.addItem(u);
        }

        modeloEmprestimos.setRowCount(0);
        for (Emprestimo emp : biblioteca.getEmprestimos()) {
            String devolucao = "-";
            if (emp.getDataDevolucao() != null) {
                devolucao = emp.getDataDevolucao().format(FORMATO_DATA);
            }
            modeloEmprestimos.addRow(new Object[]{
                    emp.getItem().getTitulo(),
                    emp.getUsuario().getNome(),
                    emp.getDataEmprestimo().format(FORMATO_DATA),
                    emp.getDataPrevistaDevolucao().format(FORMATO_DATA),
                    devolucao,
                    emp.getStatus()});// Preenche a tabela de empréstimos com os dados atuais, incluindo título do item, nome do usuário, datas de empréstimo e devolução, e status do empréstimo.
        }
    }

    /** Percorre a lista como List<Item>. */
    private void preencherAcervo(List<Item> itens) {
        modeloAcervo.setRowCount(0);
        for (Item item : itens) {
            String situacao = "Emprestado";
            if (item.isDisponivel()) {
                situacao = "Disponível";
            }
            modeloAcervo.addRow(new Object[]{
                    item.getCodigo(), item.getTipo(), item.getTitulo(), item.getAno(),
                    item.getResponsavel(), situacao});
        }
    }

    // Ações 

    private void buscarPorTitulo() {
        preencherAcervo(biblioteca.buscarItem(campoBuscaTitulo.getText()));
    }

    private void buscarPorAutorAno() {
        try {
            int ano = Integer.parseInt(campoBuscaAno.getText().trim());//Coverte o texto para inteiro.
            preencherAcervo(biblioteca.buscarItem(campoBuscaAutor.getText(), ano));
        } catch (NumberFormatException ex) {
            erro("O ano deve ser um número inteiro.");
        }
    }

    private void cadastrarItem() {
        try {
            String titulo = campoTitulo.getText();
            int ano = Integer.parseInt(campoAno.getText().trim());
            if (comboTipo.getSelectedItem().equals("Livro")) {
                int paginas = Integer.parseInt(campoPaginas.getText().trim());
                biblioteca.cadastrarLivro(titulo, ano, campoAutor.getText(), campoIsbn.getText(), paginas);
            } else {
                int edicao = Integer.parseInt(campoEdicao.getText().trim());
                biblioteca.cadastrarRevista(titulo, ano, edicao,
                        campoPeriodicidade.getText(), campoEditora.getText());
            }
            limparCamposItem();
            atualizarTudo();
            JOptionPane.showMessageDialog(this, "Item cadastrado com sucesso!");
        } catch (NumberFormatException ex) {
            erro("Ano, páginas e edição devem ser números inteiros.");
        } catch (IllegalArgumentException ex) {
            erro(ex.getMessage());
        }
    }

    private void cadastrarUsuario() {
        try {
            biblioteca.cadastrarUsuario(campoNomeUsuario.getText(), campoEmailUsuario.getText());
            campoNomeUsuario.setText("");
            campoEmailUsuario.setText("");
            atualizarTudo();
        } catch (IllegalArgumentException ex) {
            erro(ex.getMessage());
        }
    }

    private void excluirItem() {
        int codigo = codigoSelecionado(); //Se não houver item selecionado, retorna -1 e exibe uma mensagem de erro.
        if (codigo == -1) {
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o item selecionado?", "Excluir item", JOptionPane.YES_NO_OPTION);
        if (opcao != JOptionPane.YES_OPTION) { //Se o usuário escolher "Não" na caixa de diálogo de confirmação, a função retorna sem excluir o item.
            return;
        }
        try {
            if (biblioteca.removerItem(codigo)) {
                atualizarTudo();
            } else {
                erro("Este item está emprestado e não pode ser excluído.\nRegistre a devolução primeiro.");
            }
        } catch (ItemNaoEncontradoException ex) {
            erro(ex.getMessage());
        }
    }

    private void excluirUsuario() {
        int id = usuarioSelecionado();
        if (id == -1) {
            return;
        }
        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o usuário selecionado?", "Excluir usuário", JOptionPane.YES_NO_OPTION);
        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (biblioteca.removerUsuario(id)) {
                atualizarTudo();
            } else {
                erro("Este usuário possui empréstimo ativo e não pode ser excluído.\nRegistre a devolução primeiro.");
            }
        } catch (UsuarioNaoEncontradoException ex) {
            erro(ex.getMessage());
        }
    }

    private void emprestar() {
        int codigo = codigoSelecionado();
        if (codigo == -1) {
            return;
        }
        Usuario usuario = (Usuario) comboUsuarios.getSelectedItem();
        if (usuario == null) {
            erro("Cadastre e selecione um usuário.");
            return;
        }
        String texto = JOptionPane.showInputDialog(this,
                "Data prevista de devolução (dd/MM/aaaa).\nDeixe em branco para usar o prazo padrão:",
                "Emprestar", JOptionPane.QUESTION_MESSAGE);
        if (texto == null) {
            return; // o usuário cancelou
        }
        try {
            LocalDate prevista = null;
            if (!texto.trim().isEmpty()) {
                prevista = LocalDate.parse(texto.trim(), FORMATO_DATA);
            }
            Emprestimo emprestimo = biblioteca.emprestar(codigo, usuario.getId(), prevista);
            atualizarTudo();
            JOptionPane.showMessageDialog(this, "Empréstimo registrado. Devolução prevista: "
                    + emprestimo.getDataPrevistaDevolucao().format(FORMATO_DATA));
        } catch (DateTimeParseException ex) {
            erro("Data inválida. Use o formato dd/MM/aaaa.");
        } catch (ItemIndisponivelException ex) {
            erro(ex.getMessage());
        } catch (UsuarioNaoEncontradoException ex) {
            erro(ex.getMessage());
        } catch (ItemNaoEncontradoException ex) {
            erro(ex.getMessage());
        } catch (IllegalArgumentException ex) {
            erro(ex.getMessage());
        }
    }

    private void devolver() {
        int codigo = codigoSelecionado();
        if (codigo == -1) {
            return;
        }
        try {
            biblioteca.devolver(codigo);
            atualizarTudo();
            JOptionPane.showMessageDialog(this, "Devolução registrada.");
        } catch (ItemNaoEncontradoException ex) {
            erro(ex.getMessage());
        }
    }

    private void mostrarDetalhes() {
        int codigo = codigoSelecionado();
        if (codigo == -1) {
            return;
        }
        try {
            Item item = biblioteca.buscarItemPorCodigo(codigo);
            JOptionPane.showMessageDialog(this, item.exibirDetalhes(), "Detalhes",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (ItemNaoEncontradoException ex) {
            erro(ex.getMessage());
        }
    }

    /** Retorna o código do item selecionado na tabela do acervo, ou -1 (com aviso) se não houver seleção. */
    private int codigoSelecionado() {
        int linha = tabelaAcervo.getSelectedRow();
        if (linha == -1) {
            erro("Selecione um item na tabela.");
            return -1;
        }
        return (Integer) modeloAcervo.getValueAt(linha, 0);
    }

    /** Retorna o ID do usuário selecionado na tabela de usuários, ou -1 (com aviso) se não houver seleção. */
    private int usuarioSelecionado() {
        int linha = tabelaUsuarios.getSelectedRow();
        if (linha == -1) {
            erro("Selecione um usuário na tabela.");
            return -1;
        }
        return (Integer) modeloUsuarios.getValueAt(linha, 0);
    }

    private void limparCamposItem() {
        campoTitulo.setText("");
        campoAno.setText("");
        campoAutor.setText("");
        campoIsbn.setText("");
        campoPaginas.setText("");
        campoEdicao.setText("");
        campoPeriodicidade.setText("");
        campoEditora.setText("");
    } //Limpa todos os campos de entrada do formulário de cadastro de item, preparando a interface para o próximo cadastro e evitando que dados antigos permaneçam nos campos.

    // Persistência e encerramento 

    /** Salva o estado em disco. Devolve true se deu certo. */
    private boolean salvar(boolean avisar) {
        try {
            gerenciador.salvar(biblioteca);
            if (avisar) {
                JOptionPane.showMessageDialog(this, "Dados salvos em:\n" + gerenciador.getCaminho());
            }
            return true;
        } catch (IOException ex) {
            erro("Falha ao salvar: " + ex.getMessage());
            return false;
        }
    }

    private void sair() {
        if (salvar(false)) {//Se o salvamento for bem-sucedido, fecha a janela e encerra a aplicação.
            dispose(); //Fecha a janela principal da aplicação, liberando os recursos associados a ela.
            System.exit(0);
        } else {
            int opcao = JOptionPane.showConfirmDialog(this,
                    "Não foi possível salvar. Sair mesmo assim?", "Sair", JOptionPane.YES_NO_OPTION); //Exibe uma caixa de diálogo de confirmação perguntando ao usuário se deseja sair mesmo sem salvar os dados, caso o salvamento tenha falhado.
            if (opcao == JOptionPane.YES_OPTION) {
                dispose();
                System.exit(0);
            }
        }
    }

    private void erro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);//Exibe uma caixa de diálogo de erro com a mensagem fornecida, informando ao usuário sobre problemas ou falhas ocorridas durante a execução da aplicação.
    }
}