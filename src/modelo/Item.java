package modelo;

import java.io.Serializable;

/**
 * Classe Mãe de qualquer item do acervo. Reúne os atributos comuns a todos os tipos de item, como código, título, ano e disponibilidade.
 * Também define métodos abstratos que devem ser implementados nas subclasses. 
 */
public abstract class Item implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int codigo;
    private String titulo;
    private int ano;
    private boolean disponivel;

    // Construtor protegido, usado pelas subclasses Livro e Revista.
    protected Item(int codigo, String titulo, int ano) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser vazio.");
        }
        if (ano <= 0) {
            throw new IllegalArgumentException("O ano deve ser positivo.");
        }
        this.codigo = codigo;
        this.titulo = titulo.trim();
        this.ano = ano;
        this.disponivel = true;
    }

    public int getCodigo() { 
        return codigo; 
    }
    public String getTitulo() { 
        return titulo; 
    }
    public int getAno() { 
        return ano; 
    }
    public boolean isDisponivel() { 
        return disponivel; 
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser vazio.");
        }
        this.titulo = titulo.trim();
    }

    public void setAno(int ano) {
        if (ano <= 0) {
            throw new IllegalArgumentException("O ano deve ser positivo.");
        }
        this.ano = ano;
    }

    public void setDisponivel(boolean disponivel) { 
        this.disponivel = disponivel; 
    }

    /** Nome do tipo do item ex: Livro ou Revista. */
    public abstract String getTipo();

    /** Autor ou editora: quem responde pela obra. */
    public abstract String getResponsavel();

    /** Prazo padrão de devolução, em dias, que varia conforme o tipo. */
    public abstract int getPrazoDevolucaoDias();

    /** Texto com todos os detalhes do item. Sobrescrito nas subclasses. */
    public abstract String exibirDetalhes();

    /** Linhas de detalhe comuns a todos os itens. */
    protected String detalhesComuns() {
        return "Código: " + codigo
                + "\nTítulo: " + titulo
                + "\nAno: " + ano
                + "\nSituação: " + (disponivel ? "Disponível" : "Emprestado");
    }

    @Override
    public String toString() {
        return codigo + " - " + titulo;
    }
}
