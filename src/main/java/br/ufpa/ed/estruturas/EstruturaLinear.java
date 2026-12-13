package br.ufpa.ed.estruturas;

// Classe mae abstrata com o que lista, pilha e fila tem em comum
public abstract class EstruturaLinear<E> {
    protected int tamanho;

    public EstruturaLinear() {
        this.tamanho = 0;
    }

    public int tamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    // Ajuda as classes filhas a lancarem a excecao propria quando estiver vazia
    protected void verificarNaoVazia(String nomeEstrutura) {
        if (estaVazia()) {
            throw new EstruturaVaziaException("A " + nomeEstrutura + " esta vazia.");
        }
    }

    public abstract void limpar();
}
