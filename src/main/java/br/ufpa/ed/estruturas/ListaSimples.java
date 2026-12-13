package br.ufpa.ed.estruturas;

import java.util.Iterator;
import java.util.NoSuchElementException;

// Lista simplesmente encadeada feita do zero usando No<E> e implementando Iterable<E>
public class ListaSimples<E> extends EstruturaLinear<E> implements Iterable<E> {
    private No<E> inicio;
    private No<E> fim;

    public ListaSimples() {
        super();
        this.inicio = null;
        this.fim = null;
    }

    // Metodo auxiliar privado para caminhar ate o no de um indice especifico - O(n)
    private No<E> obterNo(int indice) {
        No<E> atual = inicio;
        for (int i = 0; i < indice; i++) {
            atual = atual.proximo;
        }
        return atual;
    }

    // Adiciona no final em O(1) usando o ponteiro fim
    public void adicionar(E item) {
        No<E> novoNo = new No<>(item);
        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
        tamanho++;
    }

    // Insere em qualquer posicao valida (0 ate tamanho)
    public void inserirEm(int indice, E item) {
        if (indice < 0 || indice > tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido: " + indice);
        }

        if (indice == tamanho) {
            adicionar(item);
            return;
        }

        No<E> novoNo = new No<>(item);
        if (indice == 0) {
            novoNo.proximo = inicio;
            inicio = novoNo;
        } else {
            No<E> anterior = obterNo(indice - 1);
            novoNo.proximo = anterior.proximo;
            anterior.proximo = novoNo;
        }
        tamanho++;
    }

    // Retorna o dado na posicao informada - O(n)
    public E pegar(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido: " + indice);
        }
        return obterNo(indice).dado;
    }

    // Substitui o dado na posicao informada - O(n)
    public void trocar(int indice, E novoItem) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido: " + indice);
        }
        obterNo(indice).dado = novoItem;
    }

    // Remove o no na posicao informada e religa os ponteiros
    public E removerEm(int indice) {
        verificarNaoVazia("lista");
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido: " + indice);
        }

        E removido;
        if (indice == 0) {
            removido = inicio.dado;
            inicio = inicio.proximo;
            if (inicio == null) {
                fim = null;
            }
        } else {
            No<E> anterior = obterNo(indice - 1);
            No<E> alvo = anterior.proximo;
            removido = alvo.dado;
            anterior.proximo = alvo.proximo;

            if (alvo == fim) {
                fim = anterior;
            }
        }

        tamanho--;
        return removido;
    }

    @Override
    public void limpar() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    // Implementacao obrigatoria de Iterable<E> para percorrer a lista em O(n)
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private No<E> atual = inicio;

            @Override
            public boolean hasNext() {
                return atual != null;
            }

            @Override
            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("Nao ha mais elementos na lista.");
                }
                E dado = atual.dado;
                atual = atual.proximo;
                return dado;
            }
        };
    }
}

