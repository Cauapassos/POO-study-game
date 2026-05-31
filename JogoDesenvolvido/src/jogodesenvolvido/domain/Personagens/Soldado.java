/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jogodesenvolvido.domain.Personagens;

import jogodesenvolvido.domain.armas.Arma_IF;
import jogodesenvolvido.domain.armas.Desarmado;
import jogodesenvolvido.domain.armas.Fuzil;
import jogodesenvolvido.domain.armas.Revolver;

/**
 *
 * @author alunolab10
 */
public class Soldado extends Personagem {
    { vida = 500; }

    @Override
    public javax.swing.ImageIcon desenhar() {
        return carregarImagem("/jogodesenvolvido/telas/soldado.png");
    }

    @Override
    protected boolean podeUsarArma(Arma_IF arma) {
        return isArma(arma, Desarmado.class, Revolver.class, Fuzil.class);
    }

    @Override
    protected double getMultiplicadorDano(Arma_IF arma) {
        if (arma instanceof Fuzil) {
            return 1.30;
        }
        if (arma instanceof Revolver) {
            return 1.10;
        }
        return 0.85;
    }

    @Override
    public String[] getArmasProficientes() {
        return new String[] { "Desarmado", "Revolver", "Fuzil" };
    }
}
