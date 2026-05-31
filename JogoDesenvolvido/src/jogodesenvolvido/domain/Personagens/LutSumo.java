/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jogodesenvolvido.domain.Personagens;

import jogodesenvolvido.domain.armas.Arma_IF;
import jogodesenvolvido.domain.armas.Desarmado;

/**
 *
 * @author alunolab10
 */
public class LutSumo extends Personagem {
    { vida = 700; }

    @Override
    public javax.swing.ImageIcon desenhar() {
        return carregarImagem("/jogodesenvolvido/telas/sumo.png");
    }

    @Override
    protected boolean podeUsarArma(Arma_IF arma) {
        return arma instanceof Desarmado;
    }

    @Override
    protected double getMultiplicadorDano(Arma_IF arma) {
        return 1.35;
    }

    @Override
    public String[] getArmasProficientes() {
        return new String[] { "Desarmado" };
    }
}
