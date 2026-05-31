package jogodesenvolvido;

import jogodesenvolvido.domain.Personagens.DragaoAlado;
import jogodesenvolvido.domain.Personagens.General;
import jogodesenvolvido.domain.Personagens.LutSumo;
import jogodesenvolvido.domain.Personagens.Mago;
import jogodesenvolvido.domain.Personagens.Personagem;
import jogodesenvolvido.domain.Personagens.Soldado;
import jogodesenvolvido.domain.armas.Arma_IF;
import jogodesenvolvido.domain.armas.ArmaIncompativelException;
import jogodesenvolvido.domain.armas.Desarmado;
import jogodesenvolvido.domain.armas.Faca;
import jogodesenvolvido.domain.armas.Fogo;
import jogodesenvolvido.domain.armas.Fuzil;
import jogodesenvolvido.domain.armas.Magia;
import jogodesenvolvido.domain.armas.Revolver;

import java.util.Random;

public class JogoDesenvolvido {

    public Personagem personagemPlayer;
    public Personagem personagemAdversario;

    private final Random random = new Random();

    public Personagem sortearAdversario() {
        int idx;
        int idxPlayer = getIndicePersonagem(personagemPlayer);
        do {
            idx = random.nextInt(5) + 1;
        } while (idx == idxPlayer);

        return criarPersonagem(idx);
    }

    public Personagem criarPersonagem(int escolha) {
        switch (escolha) {
            case 1: return new DragaoAlado();
            case 2: return new General();
            case 3: return new LutSumo();
            case 4: return new Mago();
            case 5: return new Soldado();
            default: return null;
        }
    }

    public int getIndicePersonagem(Personagem p) {
        if (p instanceof DragaoAlado) return 1;
        if (p instanceof General) return 2;
        if (p instanceof LutSumo) return 3;
        if (p instanceof Mago) return 4;
        if (p instanceof Soldado) return 5;
        return -1;
    }

    public int getVidaInicial(int idxPersonagem) {
        switch (idxPersonagem) {
            case 1: return 900;
            case 2: return 600;
            case 3: return 700;
            case 4: return 350;
            case 5: return 500;
            default: return 0;
        }
    }

    public String getNomePersonagem(int idx) {
        switch (idx) {
            case 1: return "DragaoAlado";
            case 2: return "General";
            case 3: return "LutSumo";
            case 4: return "Mago";
            case 5: return "Soldado";
            default: return "Desconhecido";
        }
    }

    public Arma_IF criarArma(int escolha) {
        switch (escolha) {
            case 1: return new Desarmado();
            case 2: return new Faca();
            case 3: return new Revolver();
            case 4: return new Fuzil();
            case 5: return new Magia();
            case 6: return new Fogo();
            default: return new Desarmado();
        }
    }

    public int calcularDano(int danoBase) {
        int variacao = Math.max(1, (int) (danoBase * 0.2));
        int danoFinal = danoBase - variacao + random.nextInt(variacao * 2 + 1);

        return danoFinal;
    }

    public boolean sortearCritico() {
        return random.nextInt(10) == 0;
    }

    public int aplicarDano(int vidaAtual, int dano) {
        return Math.max(0, vidaAtual - dano);
    }

    public boolean estaMorto(int vida) {
        return vida <= 0;
    }

    public boolean tentarFugir(Personagem personagem) {
        if (personagem instanceof DragaoAlado) {
            return true;
        }
        return random.nextInt(10) < 4;
    }

    public int sortearDanoAdversario() {
        return 80 + random.nextInt(121);
    }

    public void apresentacao() {
        int escolha = InOut.leInt(
                "Escolha seu personagem:\n" +
                        "2 - General (600 HP)\n" +
                        "3 - Lut Sumo (700 HP)\n" +
                        "4 - Mago (350 HP)\n" +
                        "5 - Soldado (500 HP)\n" +
                        "\nObs.: Dragao Alado aparece apenas como oponente."
        );

        if (escolha < 2 || escolha > 5) {
            InOut.MsgDeErro("Erro", "Escolha um personagem jogavel entre 2 e 5.");
            return;
        }

        this.personagemPlayer = criarPersonagem(escolha);

        if (this.personagemPlayer == null) {
            InOut.MsgDeErro("Erro", "Personagem invalido!");
            return;
        }

        InOut.MsgDeInformacao("Personagem", "Personagem salvo: " + getNomePersonagem(escolha));
    }

    public void apresentacao2() {
        boolean armaEscolhida = false;
        while (!armaEscolhida) {
            int escolhaArma = InOut.leInt(
                    "Escolha sua arma:\n" +
                            "1 - Desarmado (70 dano)\n" +
                            "2 - Faca (100 dano)\n" +
                            "3 - Revolver (120 dano)\n" +
                            "4 - Fuzil (130 dano)\n" +
                            "5 - Magia (150 dano)\n" +
                            "6 - Fogo (250 dano)"
            );
            try {
                this.personagemPlayer.setArma(criarArma(escolhaArma));
                InOut.MsgDeInformacao("Arma", "Arma salva: " + getNomeArma(escolhaArma));
                armaEscolhida = true;
            } catch (ArmaIncompativelException e) {
                InOut.MsgDeErro("Arma incompatível", e.getMessage());
            }
        }

        this.personagemAdversario = sortearAdversario();
        try {
            this.personagemAdversario.setArma(armaAdversaria(this.personagemAdversario));
        } catch (ArmaIncompativelException e) {
            throw new IllegalStateException(e);
        }

        InOut.MsgDeInformacao(
                "Batalha!",
                "Seu personagem: " + getNomePersonagem(getIndicePersonagem(personagemPlayer)) + "\n" +
                        "Adversario sorteado: " + getNomePersonagem(getIndicePersonagem(personagemAdversario))
        );
    }

    public String getNomeArma(int idx) {
        switch (idx) {
            case 1: return "Desarmado";
            case 2: return "Faca";
            case 3: return "Revolver";
            case 4: return "Fuzil";
            case 5: return "Magia";
            case 6: return "Fogo";
            default: return "Desconhecida";
        }
    }

    public Arma_IF armaAdversaria(Personagem p) {
        int idx = getIndicePersonagem(p);
        switch (idx) {
            case 1: return new Fogo();
            case 2: return new Revolver();
            case 3: return new Desarmado();
            case 4: return new Magia();
            case 5: return new Fuzil();
            default: return new Desarmado();
        }
    }
}

