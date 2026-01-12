package modelo;

import java.awt.Color;
import java.awt.Graphics;
import java.util.LinkedList;

/**
 * Classe que representa a cobra no Snake Game.
 * A cobra e composta por segmentos que se movem em conjunto,
 * e ela pode crescer ao comer frutas.
 */
public class Cobra extends Entidade {
    /**
     * Instancia unica da classe Cobra (padrão Singleton).
     */
    private static Cobra instanciaUnica = null;

    /**
     * Lista de segmentos que compoem a cobra. Cada segmento é representado por um array de inteiros {x, y}.
     */
    private LinkedList<int[]> segmentos;

    /**
     * Direcao atual da cobra.
     * <ul>
     * <li>0 = direita</li>
     * <li>1 = cima</li>
     * <li>2 = esquerda</li>
     * <li>3 = baixo</li>
     * </ul>
     */
    int direcao = 0;

    /**
     * Construtor privado para garantir o padrao Singleton.
     *
     * @param x Posição X inicial da cabeça da cobra.
     * @param y Posição Y inicial da cabeça da cobra.
     */
    private Cobra(int x, int y) {
        this.x = x;
        this.y = y;
        this.largura = 20;
        this.altura = 20;

        this.segmentos = new LinkedList<>();
        segmentos.add(new int[]{x, y}); // Inicia a cobra com a cabeça
    }

    /**
     * Obtem a instancia unica da classe Cobra.
     *
     * @return A instância unica da Cobra.
     */
    public static Cobra getInstancia() {
        if (instanciaUnica == null) {
            instanciaUnica = new Cobra(250, 250);
        }
        return instanciaUnica;
    }

    /**
     * Desenha a cobra na tela.
     *
     * @param g O contexto grafico utilizado para desenhar.
     */
    @Override
    public void desenhar(Graphics g) {
        g.setColor(Color.GREEN);
        for (int[] segmento : segmentos) {
            g.fillRect(segmento[0], segmento[1], largura, altura);
        }
    }

    /**
     * Move a cobra na direcao atual, adicionando um novo segmento na frente
     * e removendo o ultimo segmento.
     */
    public void mover() {
        int[] cabeca = segmentos.getFirst(); // Recebe posição da cabeça
        int novoX = cabeca[0];
        int novoY = cabeca[1];

        switch (direcao) {
            case 0: novoX += largura; break; // Direita
            case 1: novoY -= altura; break; // Cima
            case 2: novoX -= largura; break; // Esquerda
            case 3: novoY += altura; break; // Baixo
        }

        // Garante que a posição da nova cabeça está alinhada
        novoX = (novoX / largura) * largura;
        novoY = (novoY / altura) * altura;

        // Atualiza a posição da cabeça
        segmentos.addFirst(new int[]{novoX, novoY});
        segmentos.removeLast(); // Remove o último segmento (fazendo a cobra "andar")

        this.x = novoX;
        this.y = novoY; // Atualiza as coordenadas
    }

    /**
     * Altera a direcao da cobra, garantindo que ela nao vire para a direcao oposta.
     *
     * @param novaDirecao A nova direcao da cobra:
     * <ul>
     * <li>0 = direita</li>
     * <li>1 = cima</li>
     * <li>2 = esquerda</li>
     * <li>3 = baixo</li>
     * </ul>
     */
    public void mudarDirecao(int novaDirecao) {
        if ((novaDirecao == 0 && direcao != 2) ||
                (novaDirecao == 1 && direcao != 3) ||
                (novaDirecao == 2 && direcao != 0) ||
                (novaDirecao == 3 && direcao != 1)) {
            direcao = novaDirecao;
        }
    }

    /**
     * Faz a cobra crescer, adicionando um novo segmento na posicao da cabeça.
     */
    public void crescer() {
        int[] cabeca = segmentos.getFirst();  // Pega a posição da cabeça
        int novoX = cabeca[0];
        int novoY = cabeca[1];

        // Cria um novo segmento na direção da cabeça
        segmentos.addFirst(new int[]{novoX, novoY});
    }

    /**
     * Reseta a cobra para seu estado inicial, com tamanho padrao e posicao inicial.
     */
    public void resetar() {
        segmentos.clear();
        this.direcao = 0; // Direção inicial
        this.x = 250; // Posição inicial padrão
        this.y = 250;
        segmentos.add(new int[]{x, y}); // Reseta para posição inicial
    }

    /**
     * Obtem a lista de segmentos que compoem a cobra.
     *
     * @return A lista de segmentos da cobra.
     */
    public LinkedList<int[]> getSegmentos() {
        return segmentos;
    }
}
