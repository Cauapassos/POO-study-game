package jogodesenvolvido.telas;

import jogodesenvolvido.JogoDesenvolvido;
import jogodesenvolvido.domain.Personagens.Personagem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Arrays;

public class TelaSelecaoPersonagem extends JFrame {

    private final JogoDesenvolvido jogo;

    public TelaSelecaoPersonagem(JogoDesenvolvido jogo) {
        this.jogo = jogo;

        setTitle("Personagens");
        setSize(980, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel fundo = new JPanel(new BorderLayout());
        fundo.setBorder(new EmptyBorder(18, 20, 18, 20));
        fundo.setBackground(new Color(18, 18, 34));

        JLabel titulo = new JLabel("ESCOLHA DE PERSONAGENS", SwingConstants.CENTER);
        titulo.setFont(new Font("Serif", Font.BOLD, 30));
        titulo.setForeground(new Color(255, 208, 80));
        titulo.setBorder(new EmptyBorder(0, 0, 12, 0));
        fundo.add(titulo, BorderLayout.NORTH);

        JLabel subtitulo = new JLabel("A tela so apresenta os personagens. A escolha sera feita no InOut depois do botao Proximo.", SwingConstants.CENTER);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(200, 200, 220));
        subtitulo.setBorder(new EmptyBorder(0, 0, 14, 0));

        JLabel aviso = new JLabel("Dragao Alado nao pode ser escolhido pelo jogador e aparece so como oponente.", SwingConstants.CENTER);
        aviso.setFont(new Font("SansSerif", Font.BOLD, 12));
        aviso.setForeground(new Color(255, 170, 90));
        aviso.setBorder(new EmptyBorder(0, 0, 12, 0));

        JPanel cards = new JPanel(new GridLayout(1, 4, 12, 0));
        cards.setOpaque(false);
        cards.add(criarCard("General", "600 HP", "Lideranca e equilibrio ofensivo.", "General", new Color(140, 110, 70), jogo.criarPersonagem(2)));
        cards.add(criarCard("Lut Sumo", "700 HP", "Muita vida e impacto pesado.", "Lut Sumo", new Color(170, 90, 70), jogo.criarPersonagem(3)));
        cards.add(criarCard("Mago", "350 HP", "Poder arcano e dano elevado.", "Mago", new Color(80, 90, 180), jogo.criarPersonagem(4)));
        cards.add(criarCard("Soldado", "500 HP", "Guerreiro versatil e direto.", "Soldado", new Color(90, 150, 100), jogo.criarPersonagem(5)));

        JPanel conteudo = new JPanel();
        conteudo.setOpaque(false);
        conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        aviso.setAlignmentX(Component.CENTER_ALIGNMENT);
        cards.setAlignmentX(Component.CENTER_ALIGNMENT);
        conteudo.add(subtitulo);
        conteudo.add(Box.createVerticalStrut(8));
        conteudo.add(aviso);
        conteudo.add(Box.createVerticalStrut(14));
        conteudo.add(cards);

        JPanel centro = new JPanel(new BorderLayout(0, 14));
        centro.setOpaque(false);
        centro.add(conteudo, BorderLayout.CENTER);
        fundo.add(centro, BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 0));
        acoes.setOpaque(false);

        JButton voltar = criarBotao("Voltar", new Color(90, 90, 110));
        voltar.addActionListener(e -> {
            dispose();
            new jogodesenvolvido.telas.TelaApresentacao();
        });

        JButton proximo = criarBotao("Proximo", new Color(50, 150, 200));
        proximo.addActionListener(e -> {
            jogo.apresentacao();
            if (jogo.personagemPlayer == null) {
                return;
            }
            dispose();
            new TelaSelecaoArma(jogo);
        });

        acoes.add(voltar);
        acoes.add(proximo);

        fundo.add(acoes, BorderLayout.SOUTH);
        setContentPane(fundo);
        setVisible(true);
    }

    private JPanel criarCard(String nome, String hp, String descricao, String tituloExtra, Color cor, Personagem personagem) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(cor, 2),
                new EmptyBorder(14, 12, 14, 12)
        ));
        card.setBackground(new Color(28, 28, 44));

        JLabel topoLabel = new JLabel(tituloExtra, SwingConstants.CENTER);
        topoLabel.setFont(new Font("Serif", Font.BOLD, 16));
        topoLabel.setForeground(new Color(255, 240, 190));
        topoLabel.setBorder(new EmptyBorder(2, 0, 4, 0));

        JLabel nomeLabel = new JLabel(nome, SwingConstants.CENTER);
        nomeLabel.setFont(new Font("Serif", Font.BOLD, 18));
        nomeLabel.setForeground(new Color(255, 220, 120));

        JLabel hpLabel = new JLabel(hp, SwingConstants.CENTER);
        hpLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        hpLabel.setForeground(cor.brighter());

        JTextArea proficiencia = new JTextArea("Proficiencia: " + formatarArmas(personagem));
        proficiencia.setOpaque(false);
        proficiencia.setEditable(false);
        proficiencia.setFocusable(false);
        proficiencia.setLineWrap(true);
        proficiencia.setWrapStyleWord(true);
        proficiencia.setFont(new Font("SansSerif", Font.BOLD, 12));
        proficiencia.setForeground(new Color(200, 220, 255));
        proficiencia.setAlignmentX(Component.CENTER_ALIGNMENT);
        proficiencia.setBorder(new EmptyBorder(0, 0, 0, 0));

        JTextArea texto = new JTextArea(descricao);
        texto.setOpaque(false);
        texto.setEditable(false);
        texto.setFocusable(false);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setFont(new Font("SansSerif", Font.PLAIN, 13));
        texto.setForeground(new Color(220, 220, 235));
        texto.setBorder(new EmptyBorder(10, 4, 0, 4));

        JPanel topo = new JPanel(new BorderLayout());
        topo.setOpaque(false);
        topo.add(topoLabel, BorderLayout.NORTH);
        topo.add(nomeLabel, BorderLayout.SOUTH);

        JPanel centro = new JPanel(new GridLayout(2, 1, 0, 2));
        centro.setOpaque(false);
        centro.add(hpLabel);
        centro.add(proficiencia);

        card.add(topo, BorderLayout.NORTH);
        card.add(centro, BorderLayout.CENTER);
        card.add(texto, BorderLayout.SOUTH);
        return card;
    }

    private String formatarArmas(Personagem personagem) {
        return String.join(", ", Arrays.asList(personagem.getArmasProficientes()));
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
