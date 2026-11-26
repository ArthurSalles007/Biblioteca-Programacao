package modelo;

import java.io.Serializable;
import java.time.LocalDate;


public class Emprestimo implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Item item;
    private final Usuario usuario;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao; // null enquanto o empréstimo está ativo

    /** Cria um empréstimo usando o prazo padrão do tipo de item, quando o prazo nao eh informado no programa. */
    public Emprestimo(Item item, Usuario usuario) {
        this(item, usuario, LocalDate.now().plusDays(item.getPrazoDevolucaoDias()));
    }

    /** Cria um empréstimo com data de devolução prevista informada no programa. */
    public Emprestimo(Item item, Usuario usuario, LocalDate dataPrevistaDevolucao) {
        this.item = item;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        if (dataPrevistaDevolucao.isBefore(dataEmprestimo)) {
            throw new IllegalArgumentException("A data prevista não pode ser anterior a hoje.");
        }
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public Item getItem() { 
        return item; 
    }
    public Usuario getUsuario() { 
        return usuario; 
    }
    public LocalDate getDataEmprestimo() { 
        return dataEmprestimo; 
    }
    public LocalDate getDataPrevistaDevolucao() { 
        return dataPrevistaDevolucao; 
    }
    public LocalDate getDataDevolucao() { 
        return dataDevolucao;
    }

        /*  Retorna true se o empréstimo ainda não foi devolvido, false caso contrário. O que deixa a caixa "dataDevolucao" nula, 
     e o método isAtrasado() compara a data de devolução com a data prevista de devolução para determinar se o empréstimo está atrasado.*/
    public boolean isAtivo() { 
        return dataDevolucao == null; 
    }

    public boolean isAtrasado() {
        LocalDate referencia = isAtivo() ? LocalDate.now() : dataDevolucao;
        return referencia.isAfter(dataPrevistaDevolucao); // verifica se a data de devolução é depois da data prevista.
    }

    /** Registra a devolução e libera o item. */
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
