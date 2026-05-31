package jogodesenvolvido.telas;

import jogodesenvolvido.JogoDesenvolvido;
import jogodesenvolvido.domain.Personagens.Personagem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TelaBatalha extends JFrame {

    private static final String[] EMOJIS = {"", "🐉", "🎖️", "🥋", "🧙", "🪖"};

    private final JogoDesenvolvido jogo;
    private final String nomeArma;
    private final String nomePlayer;
    private final String nomeAdversario;
    private final String emojiPlayer;
    private final String emojiAdversario;

    private int vidaPlayer;
    private int vidaAdversario;
    private final int vidaMaxPlayer;
    private final int vidaMaxAdversario;

    private boolean turnoPlayer = true;
    private boolean batalhaEncerrada = false;

    private JTextArea logArea;
    private JLabel lblVidaPlayer;
    private JLabel lblVidaAdversario;
    private JProgressBar barraPlayer;
    private JProgressBar barraAdversario;
    private JPanel rodapeContainer;
    private JButton btnAtacar;
    private JButton btnCorrer;
    private JButton btnFalar;

    public TelaBatalha(JogoDesenvolvido jogo, String nomeArma) {
        this.jogo = jogo;
        this.nomeArma = nomeArma;

        int idxPlayer = jogo.getIndicePersonagem(jogo.personagemPlayer);
        int idxAdversario = jogo.getIndicePersonagem(jogo.personagemAdversario);

        this.nomePlayer = jogo.getNomePersonagem(idxPlayer);
        this.nomeAdversario = jogo.getNomePersonagem(idxAdversario);
        this.emojiPlayer = EMOJIS[idxPlayer];
        this.emojiAdversario = EMOJIS[idxAdversario];

        this.vidaPlayer = jogo.personagemPlayer.vida;
        this.vidaAdversario = jogo.personagemAdversario.vida;
        this.vidaMaxPlayer = vidaPlayer;
        this.vidaMaxAdversario = vidaAdversario;

        construirUI();
        setVisible(true);

        log("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        log("⚔️  BATALHA INICIADA!");
        log(emojiPlayer + " " + nomePlayer + "  VS  " + emojiAdversario + " " + nomeAdversario);
        log("Sua arma: " + nomeArma + " (dano base: " + jogo.personagemPlayer.arma() + ")");
        log("Digite sua provocação no botão correspondente.");
        log("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    private void construirUI() {
        setTitle("Batalha: " + nomePlayer + " vs " + nomeAdversario);
        setSize(1020, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel fundo = new JPanel(new BorderLayout(10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(10, 5, 5),
                        getWidth(), getHeight(), new Color(30, 10, 10));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        fundo.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JPanel topo = new JPanel(new GridLayout(1, 3, 12, 0));
        topo.setOpaque(false);
        topo.add(criarPainelPersonagem(jogo.personagemPlayer, nomePlayer, emojiPlayer, vidaMaxPlayer, true));

        JLabel vs = new JLabel("<html><center>⚔<br><b>VS</b></center></html>", SwingConstants.CENTER);
        vs.setFont(new Font("Serif", Font.BOLD, 22));
        vs.setForeground(new Color(255, 100, 50));
        topo.add(vs);

        topo.add(criarPainelPersonagem(jogo.personagemAdversario, nomeAdversario, emojiAdversario, vidaMaxAdversario, false));

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(new Color(15, 10, 10));
        logArea.setForeground(new Color(220, 220, 200));
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);
        logArea.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JScrollPane scroll = new JScrollPane(logArea);
        scroll.setPreferredSize(new Dimension(280, 0));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(100, 60, 20), 1));

        JPanel centro = new JPanel(new BorderLayout(0, 12));
        centro.setOpaque(false);
        centro.add(topo, BorderLayout.NORTH);
        centro.add(criarPainelCentral(), BorderLayout.CENTER);

        rodapeContainer = new JPanel(new BorderLayout());
        rodapeContainer.setOpaque(false);
        rodapeContainer.add(criarPainelAcoes(), BorderLayout.CENTER);
        centro.add(rodapeContainer, BorderLayout.SOUTH);

        fundo.add(scroll, BorderLayout.WEST);
        fundo.add(centro, BorderLayout.CENTER);

        setContentPane(fundo);
    }

    private JPanel criarPainelCentral() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setOpaque(false);

        JLabel texto = new JLabel("A batalha acontece aqui. Use o chat da esquerda para ver a provocacao.");
        texto.setFont(new Font("SansSerif", Font.PLAIN, 15));
        texto.setForeground(new Color(225, 210, 200));
        painel.add(texto);
        return painel;
    }

    private JPanel criarPainelAcoes() {
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        painelBotoes.setOpaque(false);

        btnAtacar = criarBotaoAcao("⚔  ATACAR", new Color(180, 50, 50));
        btnCorrer = criarBotaoAcao("🏃 CORRER", new Color(60, 100, 160));
        btnFalar = criarBotaoAcao("💬  PROVOCAR", new Color(80, 130, 60));

        btnAtacar.addActionListener(e -> executarAtaque());
        btnCorrer.addActionListener(e -> executarCorrer());
        btnFalar.addActionListener(e -> executarFalar());

        painelBotoes.add(btnAtacar);
        painelBotoes.add(btnCorrer);
        painelBotoes.add(btnFalar);
        return painelBotoes;
    }

    private JPanel criarPainelPersonagem(Personagem personagem, String nome, String emoji, int vidaMax, boolean isPlayer) {
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.setOpaque(false);

        JLabel lblImagem = new JLabel("", SwingConstants.CENTER);
        lblImagem.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagem.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
        ImageIcon imagem = personagem.desenhar();
        if (imagem != null) {
            lblImagem.setIcon(redimensionarIcone(imagem, 135, 135));
        } else {
            lblImagem.setText(emoji);
            lblImagem.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
            lblImagem.setForeground(Color.WHITE);
        }

        JLabel lblNome = new JLabel("<html><center>" + emoji + "<br><b>" + nome + "</b></center></html>", SwingConstants.CENTER);
        lblNome.setFont(new Font("Serif", Font.BOLD, 16));
        lblNome.setForeground(isPlayer ? new Color(100, 200, 255) : new Color(255, 120, 120));

        JProgressBar barra = new JProgressBar(0, vidaMax);
        barra.setValue(vidaMax);
        barra.setStringPainted(true);
        barra.setString("❤ " + vidaMax + " / " + vidaMax);
        barra.setFont(new Font("SansSerif", Font.BOLD, 11));
        barra.setForeground(new Color(60, 200, 80));
        barra.setBackground(new Color(40, 40, 40));
        barra.setBorder(BorderFactory.createEmptyBorder());

        JLabel lblVida = new JLabel("HP: " + vidaMax, SwingConstants.CENTER);
        lblVida.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblVida.setForeground(new Color(180, 180, 180));

        if (isPlayer) {
            barraPlayer = barra;
            lblVidaPlayer = lblVida;
        } else {
            barraAdversario = barra;
            lblVidaAdversario = lblVida;
        }

        JPanel info = new JPanel(new BorderLayout(0, 4));
        info.setOpaque(false);
        info.add(lblNome, BorderLayout.NORTH);
        info.add(barra, BorderLayout.CENTER);
        info.add(lblVida, BorderLayout.SOUTH);

        p.add(lblImagem, BorderLayout.NORTH);
        p.add(info, BorderLayout.CENTER);
        return p;
    }

    private ImageIcon redimensionarIcone(ImageIcon icon, int largura, int altura) {
        Image imagem = icon.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
        return new ImageIcon(imagem);
    }

    private void executarAtaque() {
        if (batalhaEncerrada || !turnoPlayer) {
            return;
        }

        int danoBase = jogo.personagemPlayer.arma();
        boolean critico = jogo.sortearCritico();
        int danoFinal = jogo.calcularDano(danoBase);
        if (critico) {
            danoFinal = danoBase * 2;
            log("💥 ATAQUE CRÍTICO!");
        }

        vidaAdversario = jogo.aplicarDano(vidaAdversario, danoFinal);
        log("🗡️ " + nomePlayer + " atacou " + nomeAdversario + " causando " + danoFinal + " de dano!");
        atualizarBarras();

        if (jogo.estaMorto(vidaAdversario)) {
            encerrarBatalha(true);
            return;
        }
        turnoAdversario();
    }

    private void executarCorrer() {
        if (batalhaEncerrada || !turnoPlayer) {
            return;
        }

        boolean fugiu = jogo.tentarFugir(jogo.personagemPlayer);
        if (fugiu) {
            log("🏃 " + nomePlayer + " conseguiu fugir da batalha!");
            encerrarBatalha(false, true);
        } else {
            log("🏃 " + nomePlayer + " tentou correr mas foi bloqueado!");
            turnoAdversario();
        }
    }

    private void executarFalar() {
        if (batalhaEncerrada) {
            return;
        }

        String mensagem = jogo.personagemPlayer.falar();
        if (mensagem != null) {
            log("💬 " + nomePlayer + ": " + mensagem);
        } else {
            log("💬 " + nomePlayer + " tentou provocar, mas nao escreveu nada.");
        }
    }

    private void turnoAdversario() {
        turnoPlayer = false;
        desativarBotoes();

        Timer timer = new Timer(900, e -> {
            if (batalhaEncerrada) {
                return;
            }

            int danoBase = jogo.personagemAdversario.arma();
            boolean critico = jogo.sortearCritico();
            int danoFinal = jogo.calcularDano(danoBase);
            if (critico) {
                danoFinal = danoBase * 2;
                log("💥 ATAQUE CRÍTICO do adversário!");
            }

            vidaPlayer = jogo.aplicarDano(vidaPlayer, danoFinal);
            log("🔴 " + nomeAdversario + " atacou " + nomePlayer + " causando " + danoFinal + " de dano!");
            atualizarBarras();

            if (jogo.estaMorto(vidaPlayer)) {
                encerrarBatalha(false);
                return;
            }

            turnoPlayer = true;
            ativarBotoes();
            log("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            log("🎯 Seu turno!");
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void encerrarBatalha(boolean playerVenceu) {
        encerrarBatalha(playerVenceu, false);
    }

    private void encerrarBatalha(boolean playerVenceu, boolean fugiu) {
        batalhaEncerrada = true;
        desativarBotoes();

        log("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        if (fugiu) {
            log("🏳  BATALHA ENCERRADA — " + nomePlayer + " fugiu!");
        } else if (playerVenceu) {
            log("🏆  VITÓRIA! " + nomePlayer + " venceu!");
            log("💀  " + nomeAdversario + " foi derrotado!");
        } else {
            log("💀  DERROTA... " + nomePlayer + " foi derrotado!");
            log("🏆  " + nomeAdversario + " venceu!");
        }
        log("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        JButton btnNovo = criarBotaoAcao("▶  Jogar Novamente", new Color(50, 150, 80));
        btnNovo.addActionListener(e -> {
            dispose();
            new TelaApresentacao();
        });

        JButton btnSair = criarBotaoAcao("✖  Sair", new Color(140, 40, 40));
        btnSair.addActionListener(e -> System.exit(0));

        JPanel finalButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        finalButtons.setOpaque(false);
        finalButtons.add(btnNovo);
        finalButtons.add(btnSair);

        rodapeContainer.removeAll();
        rodapeContainer.add(finalButtons, BorderLayout.CENTER);
        rodapeContainer.revalidate();
        rodapeContainer.repaint();
    }

    private void atualizarBarras() {
        barraPlayer.setValue(vidaPlayer);
        barraPlayer.setString("❤ " + vidaPlayer + " / " + vidaMaxPlayer);
        float rP = (float) vidaPlayer / vidaMaxPlayer;
        barraPlayer.setForeground(rP > 0.5f ? new Color(60, 200, 80) : rP > 0.25f ? new Color(220, 180, 30) : new Color(220, 60, 60));
        lblVidaPlayer.setText("HP: " + vidaPlayer);

        barraAdversario.setValue(vidaAdversario);
        barraAdversario.setString("❤ " + vidaAdversario + " / " + vidaMaxAdversario);
        float rA = (float) vidaAdversario / vidaMaxAdversario;
        barraAdversario.setForeground(rA > 0.5f ? new Color(60, 200, 80) : rA > 0.25f ? new Color(220, 180, 30) : new Color(220, 60, 60));
        lblVidaAdversario.setText("HP: " + vidaAdversario);
    }

    private void log(String msg) {
        logArea.append(msg + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void desativarBotoes() {
        btnAtacar.setEnabled(false);
        btnCorrer.setEnabled(false);
        btnFalar.setEnabled(false);
    }

    private void ativarBotoes() {
        btnAtacar.setEnabled(true);
        btnCorrer.setEnabled(true);
        btnFalar.setEnabled(true);
    }

    private JButton criarBotaoAcao(String texto, Color cor) {
        JButton btn = new JButton(texto) {
            private boolean hover = false;
            {
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) {
                        hover = true;
                        repaint();
                    }

                    public void mouseExited(MouseEvent e) {
                        hover = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = !isEnabled() ? new Color(60, 60, 60) : hover ? cor.darker() : cor;
                g2.setColor(c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(isEnabled() ? Color.WHITE : new Color(120, 120, 120));
                g2.setFont(new Font("SansSerif", Font.BOLD, 14));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(), (getWidth() - fm.stringWidth(getText())) / 2,
                        (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
            }
        };
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(180, 45));
        return btn;
    }
}
