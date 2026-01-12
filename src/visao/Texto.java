package visao;

import modelo.Icheca;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

/**
 * Classe responsável por exibir mensagens na tela durante o jogo.
 * Implementa a interface {@link modelo.Icheca} para verificar a integridade de sua configuracao.
 */
public class Texto implements Icheca {

    /**
     * Fonte padrao utilizada para exibir mensagens.
     * Por padrao, é definida como "Arial", estilo normal, tamanho 20.
     */
    private final Font FONTE_PADRAO;

    /**
     * Construtor da classe Texto.
     * Define a fonte padrao como Arial, estilo normal e tamanho 20.
     */
    public Texto() {
        this.FONTE_PADRAO = new Font("Arial", Font.PLAIN, 20);
    }

    /**
     * Imprime uma mensagem na tela com as configuracoes especificadas.
     *
     * @param g O objeto {@link Graphics} usado para renderizar o texto.
     * @param mensagem A mensagem que será exibida na tela.
     * @param cor A cor do texto.
     * @param x A coordenada X onde o texto sera exibido.
     * @param y A coordenada Y onde o texto sera exibido.
     */
    public void imprimir(Graphics g, String mensagem, Color cor, int x, int y) {
        g.setColor(cor);
        g.setFont(FONTE_PADRAO);
        g.drawString(mensagem, x, y);
    }

    /**
     * Verifica se a fonte padrao foi corretamente configurada.
     *
     * @throws Exception Caso a fonte padrao não esteja definida.
     */
    @Override
    public void checar() throws Exception {
        if (FONTE_PADRAO == null) {
            throw new Exception("Fonte padrão não definida!");
        }
    }
}
