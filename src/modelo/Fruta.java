package modelo;

import java.awt.*;
import java.util.Random;

/**
 * Classe que representa a fruta no Snake Game.
 * A fruta aparece em uma posicao aleatoria no tabuleiro e pode ser consumida pela cobra para crescer.
 */
public class Fruta extends Entidade {
    /**
     * Instancia unica da classe Fruta (padrão Singleton).
     */
    private static Fruta instanciaUnica;

    /**
     * Largura do tabuleiro onde a fruta será gerada.
     */
    private final int LARGURA_TABULEIRO;

    /**
     * Altura do tabuleiro onde a fruta será gerada.
     */
    private final int ALTURA_TABULEIRO;

    /**
     * Tamanho de cada segmento da cobra e da fruta.
     */
    private final int TAMANHO_SEGMENTO;

    /**
     * Construtor privado para a classe Fruta, garantindo o padrão Singleton.
     *
     * @param larguraTabuleiro Largura do tabuleiro.
     * @param alturaTabuleiro Altura do tabuleiro.
     * @param tamanhoSegmento Tamanho de cada segmento da cobra e da fruta.
     */
    private Fruta(int larguraTabuleiro, int alturaTabuleiro, int tamanhoSegmento) {
        this.LARGURA_TABULEIRO = larguraTabuleiro;
        this.ALTURA_TABULEIRO = alturaTabuleiro;
        this.TAMANHO_SEGMENTO = tamanhoSegmento;
        this.largura = tamanhoSegmento;
        this.altura = tamanhoSegmento;
        gerar(); // Gera a posição inicial da fruta
    }

    /**
     * Obtém a instancia unica da classe Fruta.
     *
     * @param larguraTabuleiro Largura do tabuleiro.
     * @param alturaTabuleiro Altura do tabuleiro.
     * @param tamanhoSegmento Tamanho de cada segmento da cobra e da fruta.
     * @return A instância unica da fruta.
     */
    public static Fruta getInstancia(int larguraTabuleiro, int alturaTabuleiro, int tamanhoSegmento) {
        if (instanciaUnica == null) {
            instanciaUnica = new Fruta(larguraTabuleiro, alturaTabuleiro, tamanhoSegmento);
        }
        return instanciaUnica;
    }

    /**
     * Desenha a fruta na tela.
     *
     * @param g O contexto grafico utilizado para desenhar.
     */
    @Override
    public void desenhar(Graphics g) {
        g.setColor(Color.red);
        g.fillRect(x, y, largura, altura);
    }

    /**
     * Gera uma nova posição aleatoria para a fruta dentro dos limites do tabuleiro.
     * A posicao será sempre alinhada com os multiplos do tamanho do segmento.
     */
    public void gerar() {
        Random random = new Random();
        this.x = random.nextInt(LARGURA_TABULEIRO / TAMANHO_SEGMENTO) * TAMANHO_SEGMENTO;
        this.y = random.nextInt(ALTURA_TABULEIRO / TAMANHO_SEGMENTO) * TAMANHO_SEGMENTO;
    }
}
