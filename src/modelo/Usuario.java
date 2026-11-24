package modelo;

import java.io.Serializable;

/**
 * Pessoa cadastrada que pode realizar empréstimos.
 */
public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String nome;
    private String email;

    public Usuario(int id, String nome, String email) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        this.id = id;
        this.nome = nome.trim();
        this.email = email == null ? "" : email.trim();
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public void setEmail(String email) { this.email = email == null ? "" : email.trim(); }

    @Override
    public String toString() {
        return id + " - " + nome;
    }
}
