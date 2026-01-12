package visao;

import modelo.Cobra;
import modelo.Colisao;
import modelo.Fruta;
import modelo.Pontuacao;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

/**
 * Classe responsavel por gerenciar a tela de jogo, incluindo a renderizacao dos elementos graficos
 * do jogo, como a cobra, a fruta e a pontuacao. Alem disso, é responsavel por detectar colisoes
 * e gerenciar o estado do jogo.
 */
public class TelaJogo extends JPanel {
    private static TelaJogo instanciaUnica;

    private Cobra cobra;
    private Fruta fruta;
    private Pontuacao pontuacao;
    private Colisao colisao;
    private Texto texto;
    private boolean running = true; // Indica se o jogo está ativo

    /**
     * Construtor da classe TelaJogo.
     * Inicializa os componentes do jogo, como a cobra, a fruta, a pontuacao, a colisao e o texto.
     */
    public TelaJogo() {
        cobra = Cobra.getInstancia(); // Inicializando com a instância única
        fruta = Fruta.getInstancia(600, 600, 20);
        pontuacao = Pontuacao.getInstancia();
        colisao = new Colisao(600, 600); // Tamanho do tabuleiro
        texto = new Texto();
    }

    /**
     * Método para obter a instancia unica de TelaJogo.
     *
     * @return A instância unica de TelaJogo.
     */
    public static TelaJogo getInstancia() {
        if (instanciaUnica == null) {
            instanciaUnica = new TelaJogo();
        }
        return instanciaUnica;
    }

    /**
     * Metodo que pinta os componentes na tela do jogo.
     * Dependendo do estado do jogo, desenha a cobra, a fruta e a pontuacao.
     * Se o jogo acabou, exibe a mensagem "Fim de Jogo".
     *
     * @param g O objeto Graphics utilizado para desenhar na tela.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);

        if (running) {
            cobra.desenhar(g);
            fruta.desenhar(g);
            texto.imprimir(g, "Pontos: " + pontuacao.getPontos(), Color.YELLOW, 0, 20);
        } else {
            texto.imprimir(g, "Fim de Jogo!", Color.red, 240, 300);
        }
    }

    /**
     * Metodo responsavel por mover a cobra a cada atualização do jogo.
     * Verifica colisões com a borda, o corpo da cobra e a fruta.
     * Caso haja colisão com a fruta, faz a cobra crescer e aumenta a pontuacao.
     *
     * Atualiza o estado do jogo e repinta a tela.
     */
    public void moverCobra() {
        if (running) {
            cobra.mover();

            // Verifica colisões
            if (colisao.verificaColisaoBorda(cobra) || colisao.verificaColisaoCorpo(cobra)) {
                running = false; // Fim de jogo
            }

            if (colisao.verificaColisaoComFruta(fruta)) {
                cobra.crescer();
                fruta.gerar();
                pontuacao.adicionarPontos();
            }

            repaint(); // Atualiza a tela
        }
    }

    /**
     * Metodo que muda a direcao da cobra com base na direcao passada como parametro.
     *
     * @param novaDirecao A nova direcao que a cobra deve seguir.
     * <ul>
     * <li>0 = direita</li>
     * <li>1 = cima</li>
     * <li>2 = esquerda</li>
     * <li>3 = baixo</li>
     * </ul>
     */
    public void mudarDirecao(int novaDirecao) {
        cobra.mudarDirecao(novaDirecao);
    }

    /**
     * Metodo que reinicia o jogo. Reseta a cobra, a fruta, a pontuacao e o estado do jogo.
     */
    public void reiniciarJogo() {
        cobra = Cobra.getInstancia();
        cobra.resetar(); // Recria a cobra
        fruta.gerar(); // Recria a fruta
        pontuacao.resetar();
        running = true; // Define o estado como ativo
        repaint();
    }

    /**
     * Metodo que verifica se o jogo está em execucao.
     *
     * @return {@code true} se o jogo estiver em execucao, {@code false} caso contrario.
     */
    public boolean isRunning() {
        return running;
    }
}
