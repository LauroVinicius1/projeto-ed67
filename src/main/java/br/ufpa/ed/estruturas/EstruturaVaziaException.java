package br.ufpa.ed.estruturas;

// Excecao propria para avisar quando tentamos tirar algo de uma estrutura vazia
public class EstruturaVaziaException extends RuntimeException {
    public EstruturaVaziaException(String mensagem) {
        super(mensagem);
    }
}
