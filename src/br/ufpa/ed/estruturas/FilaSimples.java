package br.ufpa.ed.estruturas;

// Fila feita do zero ligando nos do inicio ao fim (primeiro a entrar e o primeiro a sair)
public class FilaSimples<E> extends EstruturaLinear<E> {
    private No<E> inicio;
    private No<E> fim;

    public FilaSimples() {
        super();
        this.inicio = null;
        this.fim = null;
    }

    public void enfileirar(E item) {
        No<E> novoNo = new No<>(item);
        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            // Liga o ultimo da fila ao novo no e atualiza o fim
            fim.proximo = novoNo;
            fim = novoNo;
        }
        tamanho++;
    }

    public E desenfileirar() {
        verificarNaoVazia("fila");
        E dadoInicio = inicio.dado;
        inicio = inicio.proximo;
        tamanho--;

        // Se a fila ficou vazia depois de tirar, zera o fim tambem
        if (inicio == null) {
            fim = null;
        }
        return dadoInicio;
    }

    public E verPrimeiro() {
        verificarNaoVazia("fila");
        return inicio.dado;
    }

    @Override
    public void limpar() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }
}
