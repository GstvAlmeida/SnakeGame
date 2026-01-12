package modelo;

import java.util.LinkedList;

/**
 * Classe responsavel por verificar colisaes no Snake Game.
 * Inclui metodos para detectar colisoes com fruta, bordas do tabuleiro e a propria cobra.
 */
public class Colisao {

    /**
     * Largura do tabuleiro do jogo.
     */
    private final int LARGURA_TABULEIRO;

    /**
     * Altura do tabuleiro do jogo.
     */
    private final int ALTURA_TABULEIRO;

    /**
     * Construtor da classe Colisao.
     *
     * @param larguraTabuleiro Largura do tabuleiro do jogo.
     * @param alturaTabuleiro Altura do tabuleiro do jogo.
     */
    public Colisao(int larguraTabuleiro, int alturaTabuleiro) {
        this.LARGURA_TABULEIRO = larguraTabuleiro;
        this.ALTURA_TABULEIRO = alturaTabuleiro;
    }

    /**
     * Verifica se a cabeça da cobra colidiu com a fruta.
     *
     * @param fruta A instancia da fruta no jogo.
     * @return {@code true} se a cabeca da cobra estiver na mesma posicao da fruta, {@code false} caso contrario.
     */
    public boolean verificaColisaoComFruta(Fruta fruta) {
        // Obtém a instância única da cobra
        Cobra cobra = Cobra.getInstancia();

        // Obtém a posição da cabeça
        int[] cabeca = cobra.getSegmentos().getFirst();

        // Verifica se a posição da cabeça é a mesma da fruta.
        return cabeca[0] == fruta.getX() && cabeca[1] == fruta.getY();
    }

    /**
     * Verifica se a cabeça da cobra colidiu com as bordas do tabuleiro.
     *
     * @param cobra A instância da cobra no jogo.
     * @return {@code true} se a cabeça da cobra estiver fora dos limites do tabuleiro, {@code false} caso contrario.
     */
    public boolean verificaColisaoBorda(Cobra cobra) {
        int[] cabeca = cobra.getSegmentos().getFirst();
        return cabeca[0] < 0 || cabeca[0] >= LARGURA_TABULEIRO || cabeca[1] < 0 || cabeca[1] >= ALTURA_TABULEIRO;
    }

    /**
     * Verifica se a cabeça da cobra colidiu com o proprio corpo.
     *
     * @param cobra A instancia da cobra no jogo.
     * @return {@code true} se a cabeça da cobra estiver na mesma posicao de algum dos segmentos do corpo, {@code false} caso contrario.
     */
    public boolean verificaColisaoCorpo(Cobra cobra) {
        LinkedList<int[]> segmentos = cobra.getSegmentos();
        int[] cabeca = segmentos.getFirst();

        // Verifica se a cabeça da cobra está colidindo com algum segmento.
        for (int i = 1; i < segmentos.size(); i++) {
            if (segmentos.get(i)[0] == cabeca[0] && segmentos.get(i)[1] == cabeca[1]) {
                return true; // Colidiu com o corpo
            }
        }
        return false;
    }
}
