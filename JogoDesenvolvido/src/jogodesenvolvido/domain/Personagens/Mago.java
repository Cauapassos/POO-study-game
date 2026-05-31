/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jogodesenvolvido.domain.Personagens;

import jogodesenvolvido.domain.armas.Arma_IF;
import jogodesenvolvido.domain.armas.Desarmado;
import jogodesenvolvido.domain.armas.Magia;

/**
 *
 * @author alunolab10
 */
public class Mago extends Personagem {
    { vida = 350; }

    @Override
    public javax.swing.ImageIcon desenhar() {
        return carregarImagem("/jogodesenvolvido/telas/mago.png");
    }

    @Override
    protected boolean podeUsarArma(Arma_IF arma) {
        return isArma(arma, Magia.class, Desarmado.class);
    }

    @Override
    protected double getMultiplicadorDano(Arma_IF arma) {
        if (arma instanceof Magia) {
            return 1.30;
        }
        return 0.90;
    }

    @Override
    public String[] getArmasProficientes() {
        return new String[] { "Desarmado", "Magia" };
    }
}
