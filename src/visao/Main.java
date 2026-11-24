package visao;

import controle.Biblioteca;
import persistencia.GerenciadorArquivos;

import java.io.IOException;
import javax.swing.JOptionPane;

/**
 * Ponto de entrada: carrega o estado salvo (se existir) e abre a tela principal.
 */
public class Main {
    public static void main(String[] args) {
        GerenciadorArquivos gerenciador = new GerenciadorArquivos();
        Biblioteca biblioteca;
        try {
            biblioteca = gerenciador.carregar();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Não foi possível ler o arquivo salvo. Iniciando com dados vazios.\n" + e.getMessage(),
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            biblioteca = new Biblioteca();
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "O arquivo salvo está em um formato desconhecido. Iniciando com dados vazios.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            biblioteca = new Biblioteca();
        }
        TelaPrincipal tela = new TelaPrincipal(biblioteca, gerenciador);
        tela.setVisible(true);
    }
}
