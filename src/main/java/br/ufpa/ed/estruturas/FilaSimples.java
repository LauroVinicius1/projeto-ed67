package br.ufpa.ed.estruturas;

public class FilaSimples<E> extends EstruturaLinear<E> {
    private static class No<T> {
        T dado;
        No<T> proximo;

        No(T dado) {
            this.dado = dado;
        }
    }

    private No<E> inicio;
    private No<E> fim;

    public void enfileirar(E elemento) {
        No<E> novo = new No<>(elemento);
        if (estaVazia()) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        tamanho++;
    }

    public E desenfileirar() {
        if (estaVazia()) {
            throw new EstruturaVaziaException("A fila esta vazia.");
        }
        E valor = inicio.dado;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return valor;
    }

    public E frente() {
        if (estaVazia()) {
            throw new EstruturaVaziaException("A fila esta vazia.");
        }
        return inicio.dado;
    }

    @Override
    public void limpar() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }
}
