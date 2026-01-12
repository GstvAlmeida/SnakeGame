package controle;

import visao.TelaJogo;
import javax.swing.JFrame;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.Timer;

/**
 * Classe responsavel por controlar o fluxo do jogo, incluindo a criacao da janela,
 * gerenciamento da tela de jogo e controle das teclas pressionadas pelo usuario.
 */
public class Jogo {
    private TelaJogo tela;
    private JFrame janela;
    private Timer timer;

    /**
     * Construtor da classe Jogo.
     * Configura a janela do jogo, adiciona a tela de jogo e configura os eventos para as teclas.
     */
    public Jogo() {
        janela = new JFrame("Snake Game");
        tela = TelaJogo.getInstancia();

        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setSize(615, 615);
        janela.add(tela);
        janela.setVisible(true);

        janela.addKeyListener(new KeyAdapter() {
            /**
             * Lida com o evento de tecla pressionada.
             * Se o jogo não estiver em execucao, reinicia o jogo. Caso contrario,
             * muda a direcao da cobra conforme a tecla pressionada.
             *
             * @param e O evento de tecla pressionada.
             */
            @Override
            public void keyPressed(KeyEvent e) {
                if (!tela.isRunning()) {
                    // Reinicia o jogo se ele tiver terminado
                    tela.reiniciarJogo();
                } else {
                    // Controla o movimento da cobra enquanto o jogo está ativo
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_UP: tela.mudarDirecao(1); break;   // Cima
                        case KeyEvent.VK_DOWN: tela.mudarDirecao(3); break; // Baixo
                        case KeyEvent.VK_LEFT: tela.mudarDirecao(2); break; // Esquerda
                        case KeyEvent.VK_RIGHT: tela.mudarDirecao(0); break; // Direita
                    }
                }
            }
        });

        iniciarJogo();
    }

    /**
     * Inicia o jogo, configurando um {@link Timer} para atualizar a posicao da cobra
     * a cada 120 milissegundos.
     */
    public void iniciarJogo() {
        timer = new Timer(120, e -> {
            tela.moverCobra();
        });
        timer.start();
    }

    /**
     * Cria uma instância da classe {@link Jogo} para rodar o jogo.
     *
     * @param args Argumentos passados pela linha de comando (nao usados).
     */
    public static void main(String[] args) {
        new Jogo();
    }
}
