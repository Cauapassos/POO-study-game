package jogodesenvolvido.domain.Personagens;

import jogodesenvolvido.domain.armas.Arma_IF;
import jogodesenvolvido.domain.armas.Desarmado;
import jogodesenvolvido.domain.armas.Fogo;

import java.util.Random;


public class DragaoAlado extends Personagem {

    { vida = 900; }

    @Override
    public javax.swing.ImageIcon desenhar() {
        return carregarImagem("/jogodesenvolvido/telas/dragao.png");
    }

    @Override
    public String falar() {
        return null;
    }

    @Override
    public boolean correr() {
        return voar();
    }
    public boolean voar(){
        Random random = new Random();
        return random.nextInt(10)+1 >3;
    }

    @Override
    protected boolean podeUsarArma(Arma_IF arma) {
        return isArma(arma, Fogo.class, Desarmado.class);
    }

    @Override
    protected double getMultiplicadorDano(Arma_IF arma) {
        if (arma instanceof Fogo) {
            return 1.35;
        }
        return 1.0;
    }

    @Override
    public String[] getArmasProficientes() {
        return new String[] { "Desarmado", "Fogo" };
    }
}
