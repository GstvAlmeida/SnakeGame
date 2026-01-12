package modelo;

/**
 * Classe responsavel por gerenciar a pontuacao do jogo.
 * Implementa o padrao Singleton para garantir que apenas uma instancia da pontuacao seja usada.
 */
public class Pontuacao {

    /**
     * Instancia unica da classe Pontuacao (padrao Singleton).
     */
    private static Pontuacao instanciaUnica = null;

    /**
     * Pontuacao atual do jogador.
     */
    private int pontos;

    /**
     * Construtor privado para impedir a criacao de multiplas instancias da classe.
     * A pontuacao inicial e configurada como zero.
     */
    private Pontuacao() {
        this.pontos = 0;
    }

    /**
     * Retorna a instancia unica da classe Pontuacao.
     *
     * @return A instancia unica de Pontuacao.
     */
    public static Pontuacao getInstancia() {
        if (instanciaUnica == null) {
            instanciaUnica = new Pontuacao();
        }
        return instanciaUnica;
    }

    /**
     * Adiciona um ponto a pontuacao atual.
     */
    public void adicionarPontos() {
        this.pontos++;
    }

    /**
     * Reseta a pontuacao para zero.
     */
    public void resetar() {
        this.pontos = 0;
    }

    /**
     * Retorna a pontuacao atual do jogador.
     *
     * @return A pontuacao atual.
     */
    public int getPontos() {
        return this.pontos;
    }
}
