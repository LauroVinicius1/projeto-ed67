package br.ufpa.ed.estruturas;

// No simples para ligar os elementos na pilha e na fila sem usar classes prontas do Java
public class No<E> {
    public E dado;
    public No<E> proximo;

    public No(E dado) {
        this.dado = dado;
        this.proximo = null;
    }
}
