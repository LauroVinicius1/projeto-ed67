package br.ufpa.ed.estruturas;

public class ListaSimples<E> extends EstruturaLinear<E> {
    private static class No<T> {
        T dado;
        No<T> proximo;

        No(T dado) {
            this.dado = dado;
        }
    }

    private No<E> cabeca;

    public void adicionar(E elemento) {
        No<E> novo = new No<>(elemento);
        if (cabeca == null) {
            cabeca = novo;
        } else {
            No<E> atual = cabeca;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
        tamanho++;
    }

    public void inserirEm(int indice, E elemento) {
        if (indice < 0 || indice > tamanho) {
            throw new IndexOutOfBoundsException("Indice fora do intervalo: " + indice);
        }
        No<E> novo = new No<>(elemento);
        if (indice == 0) {
            novo.proximo = cabeca;
            cabeca = novo;
        } else {
            No<E> anterior = noEm(indice - 1);
            novo.proximo = anterior.proximo;
            anterior.proximo = novo;
        }
        tamanho++;
    }

    public E obter(int indice) {
        if (estaVazia()) {
            throw new EstruturaVaziaException("A lista esta vazia.");
        }
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice fora do intervalo: " + indice);
        }
        return noEm(indice).dado;
    }

    public void definir(int indice, E elemento) {
        if (estaVazia()) {
            throw new EstruturaVaziaException("A lista esta vazia.");
        }
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice fora do intervalo: " + indice);
        }
        noEm(indice).dado = elemento;
    }

    public E removerEm(int indice) {
        if (estaVazia()) {
            throw new EstruturaVaziaException("A lista esta vazia.");
        }
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice fora do intervalo: " + indice);
        }
        E removido;
        if (indice == 0) {
            removido = cabeca.dado;
            cabeca = cabeca.proximo;
        } else {
            No<E> anterior = noEm(indice - 1);
            No<E> alvo = anterior.proximo;
            removido = alvo.dado;
            anterior.proximo = alvo.proximo;
        }
        tamanho--;
        return removido;
    }

    @Override
    public void limpar() {
        cabeca = null;
        tamanho = 0;
    }

    private No<E> noEm(int indice) {
        No<E> atual = cabeca;
        for (int i = 0; i < indice; i++) {
            atual = atual.proximo;
        }
        return atual;
    }
}
