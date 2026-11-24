package visao;

import javax.swing.table.DefaultTableModel;

/**
 * Modelo de tabela cujas células não podem ser editadas pelo usuário.
 */
public class ModeloTabela extends DefaultTableModel {
    private static final long serialVersionUID = 1L;

    public ModeloTabela(String[] colunas) {
        super(colunas, 0);
    }

    @Override
    public boolean isCellEditable(int linha, int coluna) {
        return false;
    }
}
