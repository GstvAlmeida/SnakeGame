package modelo;

import java.awt.*;

/**
 * Classe abstrata que representa uma entidade no jogo.
 * Serve como base para Cobra e Fruta.
 */
public abstract class Entidade {
    /**
     * Coordenada X da entidade.
     */
    protected int x;

    /**
     * Coordenada Y da entidade.
     */
    protected int y;

    /**
     * Largura da entidade.
     */
    protected int largura;

    /**
     * Altura da entidade.
     */
    protected int altura;

    /**
     * Obtem a coordenada X da entidade.
     *
     * @return A coordenada X da entidade.
     */
    public int getX() {
        return x;
    }

    /**
     * Define a coordenada X da entidade.
     *
     * @param x A nova coordenada X da entidade.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Obtem a coordenada Y da entidade.
     *
     * @return A coordenada Y da entidade.
     */
    public int getY() {
        return y;
    }

    /**
     * Define a coordenada Y da entidade.
     *
     * @param y A nova coordenada Y da entidade.
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Obtem a largura da entidade.
     *
     * @return A largura da entidade.
     */
    public int getLargura() {
        return largura;
    }

    /**
     * Define a largura da entidade.
     *
     * @param largura A nova largura da entidade.
     */
    public void setLargura(int largura) {
        this.largura = largura;
    }

    /**
     * Obtém a altura da entidade.
     *
     * @return A altura da entidade.
     */
    public int getAltura() {
        return altura;
    }

    /**
     * Define a altura da entidade.
     *
     * @param altura A nova altura da entidade.
     */
    public void setAltura(int altura) {
        this.altura = altura;
    }

    /**
     * Metodo abstrato para desenhar a entidade na tela.
     *
     * @param g O contexto gráfico utilizado para desenhar.
     */
    public abstract void desenhar(Graphics g);
}
