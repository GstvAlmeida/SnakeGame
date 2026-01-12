package modelo;

/**
 * Interface que define o contrato para verificacao de condicoes no jogo.
 * Implementacoes dessa interface devem especificar a logica para realizar a verificacao.
 */
public interface Icheca {

    /**
     * Realiza a verificacao de uma condição especifica.
     *
     * @throws Exception Caso ocorra algum erro durante a verificacao.
     */
    void checar() throws Exception;
}
