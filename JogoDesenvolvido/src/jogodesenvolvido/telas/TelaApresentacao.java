package jogodesenvolvido.telas;

import jogodesenvolvido.JogoDesenvolvido;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

/**
 * Tela inicial do jogo - apresenta o título e botão para começar.
 */
public class TelaApresentacao extends JFrame {

    public TelaApresentacao() {
        setTitle("JogoDesenvolvido");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel painel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Fundo gradiente escuro
                GradientPaint gp = new GradientPaint(0, 0, new Color(10, 10, 30),
                        getWidth(), getHeight(), new Color(40, 10, 60));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Estrelas de fundo
                g2.setColor(new Color(255, 255, 255, 80));
                for (int i = 0; i < 80; i++) {
                    int x = (i * 97) % getWidth();
                    int y = (i * 73) % getHeight();
                    int r = (i % 3) + 1;
                    g2.fillOval(x, y, r, r);
                }

                // Título principal
                g2.setFont(new Font("Serif", Font.BOLD, 64));
                GradientPaint titleGrad = new GradientPaint(0, 150, new Color(255, 200, 50),
                        0, 220, new Color(255, 100, 0));
                g2.setPaint(titleGrad);
                String titulo = "⚔ ARENA BATTLE ⚔";
                FontMetrics fm = g2.getFontMetrics();
                int tx = (getWidth() - fm.stringWidth(titulo)) / 2;
                g2.drawString(titulo, tx, 200);

                // Subtítulo
                g2.setFont(new Font("SansSerif", Font.ITALIC, 20));
                g2.setColor(new Color(200, 200, 255));
                String sub = "Escolha seu personagem e entre na batalha!";
                FontMetrics fm2 = g2.getFontMetrics();
                int sx = (getWidth() - fm2.stringWidth(sub)) / 2;
                g2.drawString(sub, sx, 255);

                // Linha decorativa
                g2.setStroke(new BasicStroke(2));
                g2.setColor(new Color(255, 180, 0, 150));
                g2.drawLine(100, 275, 700, 275);

                // Descrição do jogo
                g2.setFont(new Font("SansSerif", Font.PLAIN, 15));
                g2.setColor(new Color(180, 180, 220));
                String[] linhas = {
                    "🗡  5 personagens únicos com habilidades especiais",
                    "🏹  Arsenal variado: Faca, Revólver, Fuzil, Magia e Fogo",
                    "🐉  Enfrente o temível Dragão Alado ou outros guerreiros",
                    "⚡  Sistema de batalha por turnos com dano real"
                };
                int ly = 310;
                for (String linha : linhas) {
                    FontMetrics fm3 = g2.getFontMetrics();
                    int lx = (getWidth() - fm3.stringWidth(linha)) / 2;
                    g2.drawString(linha, lx, ly);
                    ly += 30;
                }

                // Rodapé
                g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
                g2.setColor(new Color(120, 120, 150));
                g2.drawString("UVV - Ciência da Computação  |  POO - Atividade Avaliativa", 230, 570);
            }
        };
        painel.setLayout(null);

        // Botão JOGAR
        JButton btnJogar = criarBotao("▶  JOGAR AGORA", new Color(50, 180, 80), new Color(30, 140, 60));
        btnJogar.setBounds(280, 450, 240, 55);
        btnJogar.addActionListener(e -> {
            dispose();
            new TelaSelecaoPersonagem(new JogoDesenvolvido());
        });

        // Botão SAIR
        JButton btnSair = criarBotao("✕  SAIR", new Color(180, 50, 50), new Color(140, 30, 30));
        btnSair.setBounds(560, 450, 140, 55);
        btnSair.addActionListener(e -> System.exit(0));

        painel.add(btnJogar);
        painel.add(btnSair);
        setContentPane(painel);
        setVisible(true);
    }

    private JButton criarBotao(String texto, Color corNormal, Color corHover) {
        JButton btn = new JButton(texto) {
            private boolean hover = false;
            {
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
                    public void mouseExited(MouseEvent e)  { hover = false; repaint(); }
                });
            }
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(hover ? corHover : corNormal);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 16));
                FontMetrics fm = g2.getFontMetrics();
                int tx = (getWidth() - fm.stringWidth(getText())) / 2;
                int ty = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), tx, ty);
            }
        };
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
