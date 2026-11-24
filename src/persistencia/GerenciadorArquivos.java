package persistencia;

import controle.Biblioteca;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Salva e carrega o estado da biblioteca em disco por serialização de objetos.
 */
public class GerenciadorArquivos {
    private File arquivo;

    public GerenciadorArquivos() {
        this("biblioteca.dat");
    }

    public GerenciadorArquivos(String caminho) {
        this.arquivo = new File(caminho);
    }

    /** Grava a biblioteca inteira no arquivo. */
    public void salvar(Biblioteca biblioteca) throws IOException {
        ObjectOutputStream saida = null;
        try {
            saida = new ObjectOutputStream(new FileOutputStream(arquivo));
            saida.writeObject(biblioteca);
        } finally {
            if (saida != null) {
                saida.close();
            }
        }
    }

    /**
     * Carrega o estado salvo. Se o arquivo ainda não existir,
     * devolve uma biblioteca vazia.
     */
    public Biblioteca carregar() throws IOException, ClassNotFoundException {
        if (!arquivo.exists()) {
            return new Biblioteca();
        }
        ObjectInputStream entrada = null;
        try {
            entrada = new ObjectInputStream(new FileInputStream(arquivo));
            return (Biblioteca) entrada.readObject();
        } finally {
            if (entrada != null) {
                entrada.close();
            }
        }
    }

    public String getCaminho() {
        return arquivo.getAbsolutePath();
    }
}
