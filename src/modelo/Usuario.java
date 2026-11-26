package modelo;

import java.io.Serializable;

/**
 * Pessoa cadastrada que pode realizar empréstimos.
 * O nome deve conter só letras e o e-mail deve ter um formato válido.
 */
public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String nome;
    private String email;

    //Construtor do usuário, recebe os atributos do usuário e chama os métodos de validação de nome e email.
    public Usuario(int id, String nome, String email) {
        this.id = id;
        this.nome = validarNome(nome);
        this.email = validarEmail(email);
    }

    public int getId() { 
        return id; 
    }
    public String getNome() { 
        return nome; 
    }
    public String getEmail() { 
        return email; 
    }

    public void setNome(String nome) { 
        this.nome = validarNome(nome); 
    }

    public void setEmail(String email) { 
        this.email = validarEmail(email); 
    }

    /** Metodo que valida o nome do usuário. Garantindo que contenha apenas letras, espaços, hífen e apóstrofo. */
    private static String validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        String limpo = nome.trim();
        for (int i = 0; i < limpo.length(); i++) {
            char c = limpo.charAt(i);
            if (!Character.isLetter(c) && c != ' ' && c != '-' && c != '\'') {
                throw new IllegalArgumentException("O nome deve conter apenas letras (sem números ou símbolos).");
            }
        }
        return limpo;
    }

    /** Exige o formato nome@dominio.com  */
    private static String validarEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
        throw new IllegalArgumentException("O e-mail não pode ser vazio.");
    }
    String limpo = email.trim();
    int arroba = limpo.indexOf('@');
    int ponto = limpo.lastIndexOf('.');
    if (arroba < 1                               // precisa ter texto antes do '@'
            || arroba != limpo.lastIndexOf('@')  // só um '@'
            || ponto < arroba + 2                // precisa de texto entre '@' e o último '.'
            || ponto == limpo.length() - 1       // precisa de texto depois do '.'
            || limpo.indexOf(' ') != -1) {       // sem espaços
        throw new IllegalArgumentException("E-mail inválido. Use o formato nome@dominio.com.");
    }
    return limpo;
    }

    @Override
    public String toString() {
        return id + " - " + nome;
    }
}