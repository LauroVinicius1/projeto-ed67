package br.ufpa.ed.estruturas;

public abstract class EstruturaLinear<E> {
    protected int tamanho;

    public int tamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public abstract void limpar();
}
