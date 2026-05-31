package jogodesenvolvido.domain.Personagens;

import jogodesenvolvido.InOut;
import jogodesenvolvido.domain.armas.ArmaIncompativelException;
import jogodesenvolvido.domain.armas.Arma_IF;

import javax.swing.*;
import java.net.URL;
import java.util.Random;

public class Personagem {

    private Arma_IF arma;
    public int vida;

    public ImageIcon desenhar() {
        return carregarImagem("/jogodesenvolvido/telas/teste01.jpg");
    }

    public String falar() {
        String mensagem = InOut.leString("Insira sua mensagem ao seu oponente:");
        if (mensagem != null && !mensagem.isBlank()) {
            return mensagem.trim();
        }
        return null;
    }

    public int arma() {
        if (arma == null) {
            throw new IllegalStateException("Personagem sem arma equipada!");
        }
        return arma.usarArma();
    }

    public void setArma(Arma_IF arma) throws ArmaIncompativelException {
        if (arma == null) {
            throw new ArmaIncompativelException("Arma invalida.");
        }
        if (!podeUsarArma(arma)) {
            throw new ArmaIncompativelException(getNome() + " nao pode usar " + arma.getNome() + ".");
        }
        this.arma = arma;
    }

    public Arma_IF getArma() {
        return arma;
    }

    protected boolean podeUsarArma(Arma_IF arma) {
        return true;
    }

    protected double getMultiplicadorDano(Arma_IF arma) {
        return 1.0;
    }

    protected boolean isArma(Arma_IF arma, Class<?>... classes) {
        for (Class<?> classe : classes) {
            if (classe.isInstance(arma)) {
                return true;
            }
        }
        return false;
    }

    public String[] getArmasProficientes() {
        return new String[] { "Desarmado" };
    }

    protected String getNome() {
        return getClass().getSimpleName();
    }

    public boolean correr() {
        Random random = new Random();
        boolean fugiu = random.nextInt(10) < 4;
        if (fugiu) {
            InOut.MsgDeInformacao("Fuga!", "Voce conseguiu fugir da batalha!");
        } else {
            InOut.MsgDeAviso("Bloqueado!", "Voce tentou correr, mas foi bloqueado pelo adversario!");
        }
        return fugiu;
    }

    protected ImageIcon carregarImagem(String caminhoRecurso) {
        URL recurso = getClass().getResource(caminhoRecurso);
        if (recurso == null) {
            return null;
        }
        return new ImageIcon(recurso);
    }
}
