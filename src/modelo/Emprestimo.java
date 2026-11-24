package modelo;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Empréstimo de um {@link Item} a um {@link Usuario}, com datas e status.
 */
public class Emprestimo implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Item item;
    private final Usuario usuario;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao; // null enquanto o empréstimo está ativo

    /** Cria um empréstimo usando o prazo padrão do tipo de item. */
    public Emprestimo(Item item, Usuario usuario) {
        this(item, usuario, LocalDate.now().plusDays(item.getPrazoDevolucaoDias()));
    }

    /** Cria um empréstimo com data de devolução prevista informada. */
    public Emprestimo(Item item, Usuario usuario, LocalDate dataPrevistaDevolucao) {
        this.item = item;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        if (dataPrevistaDevolucao.isBefore(dataEmprestimo)) {
            throw new IllegalArgumentException("A data prevista não pode ser anterior a hoje.");
        }
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public Item getItem() { return item; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }

    public boolean isAtivo() { return dataDevolucao == null; }

    public boolean isAtrasado() {
        LocalDate referencia = isAtivo() ? LocalDate.now() : dataDevolucao;
        return referencia.isAfter(dataPrevistaDevolucao);
    }

    /** Registra a devolução hoje e libera o item. */
    public void registrarDevolucao() {
        this.dataDevolucao = LocalDate.now();
        this.item.setDisponivel(true);
    }

    public String getStatus() {
        if (isAtivo()) {
            return isAtrasado() ? "Atrasado" : "Em andamento";
        }
        return isAtrasado() ? "Devolvido com atraso" : "Devolvido";
    }
}
