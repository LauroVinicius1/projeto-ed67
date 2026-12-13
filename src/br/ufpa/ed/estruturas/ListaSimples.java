package br.ufpa.ed.estruturas;

// Lista feita do zero usando um vetor interno que cresce quando precisa
public class ListaSimples<E> extends EstruturaLinear<E> {
    private Object[] dados;

    public ListaSimples() {
        super();
        // Comeca com espaco para 10 itens e aumenta depois se precisar
        this.dados = new Object[10];
    }

    private void garantirCapacidade() {
        if (tamanho == dados.length) {
            Object[] novoVetor = new Object[dados.length * 2];
            for (int i = 0; i < tamanho; i++) {
                novoVetor[i] = dados[i];
            }
            dados = novoVetor;
        }
    }

    public void adicionar(E item) {
        garantirCapacidade();
        dados[tamanho] = item;
        tamanho++;
    }

    public void inserirEm(int indice, E item) {
        if (indice < 0 || indice > tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido: " + indice);
        }
        garantirCapacidade();

        // Empurra os elementos da direita uma casa para frente para abrir espaco
        for (int i = tamanho; i > indice; i--) {
            dados[i] = dados[i - 1];
        }
        dados[indice] = item;
        tamanho++;
    }

    @SuppressWarnings("unchecked")
    public E pegar(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido: " + indice);
        }
        return (E) dados[indice];
    }

    public void trocar(int indice, E novoItem) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido: " + indice);
        }
        dados[indice] = novoItem;
    }

    @SuppressWarnings("unchecked")
    public E removerEm(int indice) {
        verificarNaoVazia("lista");
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido: " + indice);
        }

        E removido = (E) dados[indice];

        // Puxa os itens de tras para tapar o buraco do item removido
        for (int i = indice; i < tamanho - 1; i++) {
            dados[i] = dados[i + 1];
        }
        dados[tamanho - 1] = null;
        tamanho--;
        return removido;
    }

    @Override
    public void limpar() {
        for (int i = 0; i < tamanho; i++) {
            dados[i] = null;
        }
        tamanho = 0;
    }
}
