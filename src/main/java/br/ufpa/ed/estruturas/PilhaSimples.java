package br.ufpa.ed.estruturas;

public class PilhaSimples<E> extends EstruturaLinear<E> {
    private static class No<T> {
        T dado;
        No<T> abaixo;

        No(T dado, No<T> abaixo) {
            this.dado = dado;
            this.abaixo = abaixo;
        }
    }

    private No<E> topo;

    public void empilhar(E elemento) {
        topo = new No<>(elemento, topo);
        tamanho++;
    }

    public E desempilhar() {
        if (estaVazia()) {
            throw new EstruturaVaziaException("A pilha esta vazia.");
        }
        E valor = topo.dado;
        topo = topo.abaixo;
        tamanho--;
        return valor;
    }

    public E topo() {
        if (estaVazia()) {
            throw new EstruturaVaziaException("A pilha esta vazia.");
        }
        return topo.dado;
    }

    @Override
    public void limpar() {
        topo = null;
        tamanho = 0;
    }
}
