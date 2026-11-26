package visao;

import javax.swing.table.DefaultTableModel;

/**
 * Modelo de tabela cujas células não podem ser editadas pelo usuário.
 */
public class ModeloTabela extends DefaultTableModel { //Herda de DefaultTableModel, que é uma implementação padrão de TableModel do Swing, mas com células não editáveis.
    private static final long serialVersionUID = 1L;

    public ModeloTabela(String[] colunas) {
        super(colunas, 0);
    }

    @Override
    public boolean isCellEditable(int linha, int coluna) { // garante que o usuário não possa editar diretamente os dados na tabela, mantendo a integridade dos dados exibidos.
        return false;
    }
}
