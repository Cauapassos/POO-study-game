package jogodesenvolvido.telas;

import jogodesenvolvido.JogoDesenvolvido;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaSelecaoArma extends JFrame {

    private final JogoDesenvolvido jogo;

    public TelaSelecaoArma(JogoDesenvolvido jogo) {
        this.jogo = jogo;

        setTitle("Armas");
        setSize(980, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel fundo = new JPanel(new BorderLayout());
        fundo.setBorder(new EmptyBorder(18, 20, 18, 20));
        fundo.setBackground(new Color(34, 20, 18));

        JLabel titulo = new JLabel("ESCOLHA DE ARMAS", SwingConstants.CENTER);
        titulo.setFont(new Font("Serif", Font.BOLD, 30));
        titulo.setForeground(new Color(255, 180, 90));
        titulo.setBorder(new EmptyBorder(0, 0, 12, 0));
        fundo.add(titulo, BorderLayout.NORTH);

        JLabel subtitulo = new JLabel("A tela so mostra as armas. A escolha sera feita no InOut depois do botao Proximo.", SwingConstants.CENTER);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(230, 220, 205));
        subtitulo.setBorder(new EmptyBorder(0, 0, 14, 0));

        JPanel cards = new JPanel(new GridLayout(1, 6, 10, 0));
        cards.setOpaque(false);
        cards.add(criarCard("Desarmado", "70 dano", "Ataque basico sem arma.", "🥊", new Color(120, 120, 120)));
        cards.add(criarCard("Faca", "100 dano", "Rapida e simples.", "🗡️", new Color(160, 130, 70)));
        cards.add(criarCard("Revolver", "120 dano", "Balanceada e pratica.", "🔫", new Color(90, 140, 180)));
        cards.add(criarCard("Fuzil", "130 dano", "Dano forte a distancia.", "🎯", new Color(90, 160, 120)));
        cards.add(criarCard("Magia", "150 dano", "Poder arcano elevado.", "✨", new Color(140, 90, 190)));
        cards.add(criarCard("Fogo", "250 dano", "Ataque mais forte do jogo.", "🔥", new Color(220, 90, 50)));

        JPanel centro = new JPanel(new BorderLayout(0, 14));
        centro.setOpaque(false);
        centro.add(subtitulo, BorderLayout.NORTH);
        centro.add(cards, BorderLayout.CENTER);
        fundo.add(centro, BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 0));
        acoes.setOpaque(false);

        JButton voltar = criarBotao("Voltar", new Color(110, 80, 70));
        voltar.addActionListener(e -> {
            dispose();
            new TelaSelecaoPersonagem(jogo);
        });

        JButton proximo = criarBotao("Proximo", new Color(180, 90, 40));
        proximo.addActionListener(e -> {
            jogo.apresentacao2();
            if (jogo.personagemPlayer == null || jogo.personagemPlayer.getArma() == null) {
                return;
            }
            dispose();
            new TelaBatalha(jogo, jogo.personagemPlayer.getArma().getClass().getSimpleName());
        });

        acoes.add(voltar);
        acoes.add(proximo);

        fundo.add(acoes, BorderLayout.SOUTH);
        setContentPane(fundo);
        setVisible(true);
    }

    private JPanel criarCard(String nome, String dano, String descricao, String emoji, Color cor) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(cor, 2),
                new EmptyBorder(14, 12, 14, 12)
        ));
        card.setBackground(new Color(42, 28, 25));

        JLabel emojiLabel = new JLabel(emoji, SwingConstants.CENTER);
        emojiLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        emojiLabel.setBorder(new EmptyBorder(0, 0, 4, 0));

        JLabel nomeLabel = new JLabel(nome, SwingConstants.CENTER);
        nomeLabel.setFont(new Font("Serif", Font.BOLD, 18));
        nomeLabel.setForeground(new Color(255, 220, 160));

        JLabel danoLabel = new JLabel(dano, SwingConstants.CENTER);
        danoLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        danoLabel.setForeground(cor.brighter());

        JTextArea texto = new JTextArea(descricao);
        texto.setOpaque(false);
        texto.setEditable(false);
        texto.setFocusable(false);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setFont(new Font("SansSerif", Font.PLAIN, 13));
        texto.setForeground(new Color(235, 230, 220));
        texto.setBorder(new EmptyBorder(10, 4, 0, 4));

        JPanel topo = new JPanel(new BorderLayout());
        topo.setOpaque(false);
        topo.add(emojiLabel, BorderLayout.NORTH);
        topo.add(nomeLabel, BorderLayout.SOUTH);

        card.add(topo, BorderLayout.NORTH);
        card.add(danoLabel, BorderLayout.CENTER);
        card.add(texto, BorderLayout.SOUTH);
        return card;
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto);
        botao.setPreferredSize(new Dimension(150, 42));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setContentAreaFilled(false);
        botao.setOpaque(true);
        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("SansSerif", Font.BOLD, 14));
        return botao;
    }
}
