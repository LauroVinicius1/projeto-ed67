package br.ufpa.ed.estruturas;

// Pilha feita do zero ligando nos pelo topo (ultimo a entrar e o primeiro a sair)
public class PilhaSimples<E> extends EstruturaLinear<E> {
    private No<E> topo;

    public PilhaSimples() {
        super();
        this.topo = null;
    }

    public void empilhar(E item) {
        No<E> novoNo = new No<>(item);
        // O novo no aponta para quem estava no topo antes e vira o novo topo
        novoNo.proximo = topo;
        topo = novoNo;
        tamanho++;
    }

    public E desempilhar() {
        verificarNaoVazia("pilha");
        E dadoTopo = topo.dado;
        topo = topo.proximo;
        tamanho--;
        return dadoTopo;
    }

    public E verTopo() {
        verificarNaoVazia("pilha");
        return topo.dado;
    }

    @Override
    public void limpar() {
        topo = null;
        tamanho = 0;
    }
}
