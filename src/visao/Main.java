package visao;

import controle.Biblioteca;
import persistencia.GerenciadorArquivos;

import java.io.IOException;
import javax.swing.JOptionPane;

/**
 * Main do programa onde tudo começa.
 */
public class Main {
    public static void main(String[] args) {
        GerenciadorArquivos gerenciador = new GerenciadorArquivos(); // Cria o gerenciador de arquivos, que vai ler e escrever o estado da biblioteca em disco.
        Biblioteca biblioteca;
        try {
            biblioteca = gerenciador.carregar();
        } catch (IOException e) { // Se não conseguir ler o arquivo, inicia com biblioteca vazia e mostra aviso.
            JOptionPane.showMessageDialog(null,
                    "Não foi possível ler o arquivo salvo. Iniciando com dados vazios.\n" + e.getMessage(),
                    "Aviso", JOptionPane.WARNING_MESSAGE); //excecao que trata erros de entrada e saída, como falha ao ler ou escrever arquivos.
            biblioteca = new Biblioteca();
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "O arquivo salvo está em um formato desconhecido. Iniciando com dados vazios.",
                    "Aviso", JOptionPane.WARNING_MESSAGE); 
            biblioteca = new Biblioteca();
        }
        TelaPrincipal tela = new TelaPrincipal(biblioteca, gerenciador);
        tela.setVisible(true); // Exibe a tela principal da aplicação, que é a interface gráfica do usuário.
    }
}
